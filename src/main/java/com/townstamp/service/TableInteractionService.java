package com.townstamp.service;

import com.townstamp.entity.*;
import com.townstamp.enums.*;
import com.townstamp.exception.*;
import com.townstamp.exception.custom.BadRequestException;
import com.townstamp.exception.custom.NotFoundException;
import com.townstamp.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class TableInteractionService {

    private final TableJoinRequestRepository joinRequestRepo;
    private final TableChatSessionRepository sessionRepo;
    private final TableEntityRepository tableRepo;
    private final TableMessageRepository messageRepo;
    private final TableVoiceNoteRepository voiceRepo;
    private final TableUserReservationRepository reservationRepo;
    private final TableLockAuditRepository lockAuditRepo;
    private final com.townstamp.repository.signupRepository signupRepo;
    private final TableInviteRepository inviteRepo;

    public TableInteractionService(
            TableJoinRequestRepository joinRequestRepo,
            TableChatSessionRepository sessionRepo,
            TableEntityRepository tableRepo,
            TableMessageRepository messageRepo,
            TableVoiceNoteRepository voiceRepo,
            TableUserReservationRepository reservationRepo,
            TableLockAuditRepository lockAuditRepo,
            com.townstamp.repository.signupRepository signupRepo,
            TableInviteRepository inviteRepo
    ) {
        this.joinRequestRepo = joinRequestRepo;
        this.sessionRepo = sessionRepo;
        this.tableRepo = tableRepo;
        this.messageRepo = messageRepo;
        this.voiceRepo = voiceRepo;
        this.reservationRepo = reservationRepo;
        this.lockAuditRepo = lockAuditRepo;
        this.signupRepo = signupRepo;
        this.inviteRepo = inviteRepo;
    }

    // 1) create join request
    @Transactional
    public TableJoinRequest createJoinRequest(Long tableId, Long requesterId, String msg) {
        TableEntity table = tableRepo.findById(tableId).orElseThrow(() -> new NotFoundException("Table not found"));
        Signup requester = signupRepo.findById(requesterId).orElseThrow(() -> new NotFoundException("User not found"));

        // Optional: prevent requests to own table
        if (table.getCreatedBy().getId().equals(requesterId)) {
            throw new BadRequestException("Creator cannot request to join own table");
        }

        // Prevent duplicate PENDING request
        if (joinRequestRepo.existsByTableIdAndRequesterIdAndStatus(tableId, requesterId, JoinRequestStatus.PENDING)) {
            throw new BadRequestException("Request already pending");
        }

        TableJoinRequest jr = new TableJoinRequest();
        jr.setTable(table);
        jr.setRequester(requester);
        jr.setMessage(msg);
        jr.setSource(InviteSource.MANUAL);
        jr.setStatus(JoinRequestStatus.PENDING);
        jr.setRequestedAt(LocalDateTime.now());
        TableJoinRequest saved = joinRequestRepo.save(jr);

        // Activity logging (optional)
        // create TableActivity etc.

        return saved;
    }

    // 2) Creator lists pending requests
    public List<TableJoinRequest> listPendingRequests(Long tableId) {
        return joinRequestRepo.findByTableIdAndStatus(tableId, JoinRequestStatus.PENDING);
    }

    // 3) Accept request -> creates session with locks/reservations
    @Transactional
    public TableChatSession acceptRequest(Long requestId, Long creatorId) {
        TableJoinRequest jr = joinRequestRepo.findById(requestId).orElseThrow(() -> new NotFoundException("JoinRequest not found"));
        TableEntity table = jr.getTable();

        if (!table.getCreatedBy().getId().equals(creatorId)) throw new BadRequestException("Not allowed");

        // count accepted/active/locked sessions for the table
        long acceptedCount = sessionRepo.countByTableAndStatusIn(table,
                Arrays.asList(ChatSessionStatus.ACTIVE, ChatSessionStatus.LOCKED, ChatSessionStatus.ENDED));

        if (acceptedCount >= 3) throw new BadRequestException("Table accept limit reached");

        // ensure no other ACTIVE session for this table (pessimistic lock)
        Optional<TableChatSession> active = sessionRepo.findActiveByTableForUpdate(table.getId());
        if (active.isPresent()) throw new BadRequestException("Another active session exists; accept later");

        // create session
        TableChatSession s = new TableChatSession();
        s.setTable(table);
        s.setCreator(table.getCreatedBy());
        s.setJoiner(jr.getRequester());
        s.setStatus(ChatSessionStatus.ACTIVE);
        s.setStartedAt(LocalDateTime.now());
        s = sessionRepo.save(s);

        // update join request
        jr.setStatus(JoinRequestStatus.ACCEPTED);
        jr.setResponseAt(LocalDateTime.now());
        joinRequestRepo.save(jr);

        // create reservations for both users: date + hourSlot
        LocalDate date = table.getEventDate();
        int hourSlot = table.getEventTime() != null ? table.getEventTime().getHour() : LocalDateTime.now().getHour();

        // check both users are free
        if (reservationRepo.existsByUserIdAndDateAndHourSlot(s.getJoiner().getId(), date, hourSlot) ||
                reservationRepo.existsByUserIdAndDateAndHourSlot(s.getCreator().getId(), date, hourSlot)) {
            throw new BadRequestException("One of the users already reserved for that time");
        }

        TableUserReservation r1 = new TableUserReservation();
        r1.setUser(s.getJoiner());
        r1.setDate(date);
        r1.setHourSlot(hourSlot);
        r1.setSession(s);
        reservationRepo.save(r1);

        TableUserReservation r2 = new TableUserReservation();
        r2.setUser(s.getCreator());
        r2.setDate(date);
        r2.setHourSlot(hourSlot);
        r2.setSession(s);
        reservationRepo.save(r2);

        // Optional: mark other pending joinRequests as REJECTED if business wants or keep pending
        // joinRequestRepo.findByTableIdAndStatus(table.getId(), JoinRequestStatus.PENDING).forEach(...)

        // TODO: Send push notification to joiner (via NotificationService)
        return s;
    }

    // 4) Upload voice (multipart) - mark uploaded and return eligibility
    @Transactional
    public TableVoiceNote uploadVoice(Long sessionId, Long userId, String fileUrl, Integer durationSec) {
        TableChatSession s = sessionRepo.findById(sessionId).orElseThrow(() -> new NotFoundException("Session not found"));
        boolean isCreator = s.getCreator().getId().equals(userId);
        boolean isJoiner = s.getJoiner().getId().equals(userId);
        if (!isCreator && !isJoiner) throw new BadRequestException("Not participant");

        TableVoiceNote vn = new TableVoiceNote();
        vn.setSession(s);
        vn.setUser(signupRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found")));
        vn.setUrl(fileUrl);
        vn.setDurationSec(durationSec);
        vn.setUploadedAt(LocalDateTime.now());
        vn = voiceRepo.save(vn);

        if (isCreator) s.setCreatorVoiceUploaded(true);
        if (isJoiner) s.setJoinerVoiceUploaded(true);
        sessionRepo.save(s);

        // create system message
        TableMessage sys = new TableMessage();
        sys.setSession(s);
        sys.setSender(signupRepo.findById(userId).orElseThrow(() -> new NotFoundException("User not found")));
        sys.setType(MessageType.SYSTEM);
        sys.setText("Voice note uploaded by user " + userId);
        sys.setIsSystem(true);
        messageRepo.save(sys);

        // TODO: notify other participant that voice uploaded
        return vn;
    }

    // 5) send message (enforce voice & 10 limit)
    @Transactional
    public TableMessage sendMessage(Long sessionId, Long senderId, String text) {
        TableChatSession s = sessionRepo.findById(sessionId).orElseThrow(() -> new NotFoundException("Session not found"));
        boolean isCreator = s.getCreator().getId().equals(senderId);
        boolean isJoiner = s.getJoiner().getId().equals(senderId);
        if (!isCreator && !isJoiner) throw new BadRequestException("Not participant");

        if (!Boolean.TRUE.equals(s.getCreatorVoiceUploaded()) || !Boolean.TRUE.equals(s.getJoinerVoiceUploaded()))
            throw new BadRequestException("Both voice notes required before messaging");

        if (isCreator && s.getCreatorMessagesSent() >= 10) throw new BadRequestException("Creator message limit reached");
        if (isJoiner && s.getJoinerMessagesSent() >= 10) throw new BadRequestException("Joiner message limit reached");

        TableMessage m = new TableMessage();
        m.setSession(s);
        m.setSender(signupRepo.findById(senderId).orElseThrow(() -> new NotFoundException("User not found")));
        m.setType(MessageType.TEXT);
        m.setText(text);
        m.setCreatedAt(LocalDateTime.now());
        m = messageRepo.save(m);

        if (isCreator) s.setCreatorMessagesSent(s.getCreatorMessagesSent() + 1);
        if (isJoiner) s.setJoinerMessagesSent(s.getJoinerMessagesSent() + 1);
        sessionRepo.save(s);

        // TODO: notify other participant (push)
        return m;
    }

    // 6) lock session (creator only)
    @Transactional
    public TableChatSession lockSession(Long sessionId, Long actorId, String reason) {
        TableChatSession s = sessionRepo.findById(sessionId).orElseThrow(() -> new NotFoundException("Session not found"));
        if (!s.getCreator().getId().equals(actorId)) throw new BadRequestException("Only creator can lock");
        s.setStatus(ChatSessionStatus.LOCKED);
        s.setLockedAt(LocalDateTime.now());
        sessionRepo.save(s);

        TableLockAudit audit = new TableLockAudit();
        audit.setTable(s.getTable());
        audit.setSession(s);
        audit.setLockedBy(s.getCreator());
        audit.setLockedAt(LocalDateTime.now());
        audit.setReason(reason);
        lockAuditRepo.save(audit);

        // Optional: mark other pending joinRequests for same table as REJECTED
        List<TableJoinRequest> pending = joinRequestRepo.findByTableIdAndStatus(s.getTable().getId(), JoinRequestStatus.PENDING);
        for (TableJoinRequest jr : pending) {
            jr.setStatus(JoinRequestStatus.REJECTED);
            jr.setResponseAt(LocalDateTime.now());
        }
        joinRequestRepo.saveAll(pending);

        // TODO: notify participants and rejected users
        return s;
    }
}

