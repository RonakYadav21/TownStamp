package com.townstamp.service;

import com.townstamp.entity.*;
import com.townstamp.entityDTO.TableCreationDTO;
import com.townstamp.entityDTO.TableEntityDTO;
import com.townstamp.enums.ActionType;
import com.townstamp.mapper.TableEntityMapper;
import com.townstamp.repository.*;
import java.math.BigDecimal;

import com.townstamp.specification.TableSpecification;
import com.townstamp.util.LoggedInUserUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TableService {

    private final signupRepository signupRepository;
    private final TableEntityRepository tableRepository;
    private final TableActivityRepository activityRepository;
    private final LoggedInUserUtil loggedInUserUtil;
    private final UserSubscriptionRepository userSubscriptionRepository;
    private final UserSubscriptionUsageRepository userSubscriptionUsageRepository;
    private final TableEntityMapper tableEntityMapper;

    public TableService(signupRepository signupRepository,
                        TableEntityRepository tableRepository,
                        TableActivityRepository activityRepository,TableEntityMapper tableEntityMapper,
                        LoggedInUserUtil loggedInUserUtil,UserSubscriptionRepository userSubscriptionRepository, UserSubscriptionUsageRepository userSubscriptionUsageRepository) {
        this.signupRepository = signupRepository;
        this.tableRepository = tableRepository;
        this.activityRepository = activityRepository;
        this.loggedInUserUtil = loggedInUserUtil;
        this.userSubscriptionRepository=userSubscriptionRepository;
        this.userSubscriptionUsageRepository=userSubscriptionUsageRepository;
        this.tableEntityMapper=tableEntityMapper;
    }

//    @Transactional
//    public TableEntity createTable(TableCreationDTO request) {
//        Long id = loggedInUserUtil.getCurrentUser().getId();
//        Signup user = signupRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        // 1️⃣ Fetch active subscription for this user
//        UserSubscription activeSubscription = userSubscriptionRepository
//                .findFirstByUserIdAndIsActiveTrueOrderByEndDateDesc(id)
//                .orElseThrow(() -> new RuntimeException("Active subscription required to create table"));
//
//        // 2️⃣ Validate subscription period
//        if (activeSubscription.getEndDate().isBefore(LocalDateTime.now())) {
//            throw new RuntimeException("Subscription expired. Please renew your plan.");
//        }
//
//        // 3️⃣ Get plan details
//        SubscriptionPlan plan = activeSubscription.getPlan();
//
//        // 4️⃣ Check how many tables user has already created
//        int createdCount = tableRepository.countByCreatedById(id);
//        if (createdCount >= plan.getMaxTableCreation()) {
//            throw new RuntimeException("Table creation limit reached for your subscription plan");
//        }
//
//        // Create table entity
//        TableEntity table = new TableEntity();
//        table.setCreatedBy(user);
//        table.setDescription(request.getDescription());
//        table.setMaxMembers(request.getMaxMembers());
//        table.setTheme(request.getTheme());
//        table.setAboutEvent(request.getAboutEvent());
//        table.setVenueName(request.getVenueName());
//        table.setVenueType(request.getVenueType());
//        table.setVenueAddress(request.getVenueAddress());
//        table.setCity(request.getCity());
//        table.setState(request.getState());
//        assert request.getLatitude() != null;
//        table.setLatitude(new BigDecimal(request.getLatitude()));
//        assert request.getLongitude() != null;
//        table.setLongitude(new BigDecimal(request.getLongitude()));
//        table.setEventDate(request.getEventDate());
//        // Assuming request.getEventTime() returns a String like "20:00:00"
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
//        assert request.getEventTime() != null;
//        table.setEventTime(LocalTime.parse(request.getEventTime(), formatter));
//        table.setGenderPreference(request.getGenderPreference());
//        table.setSplitExpense(request.getSplitExpense() != null ? request.getSplitExpense() : false);
//        table.setTableImageUrl(request.getTableImageUrl());
//        table.setIsPremium(request.getIsPremium() != null ? request.getIsPremium() : false);
//        table.setCreatedAt(LocalDateTime.now());
//        tableRepository.save(table);
//
//        // Add creator as a member
//        table.getMembers().add(user);
//
//        // Log table activity
//        TableActivity activity = new TableActivity();
//        activity.setTable(table);
//        activity.setUser(user);
//        activity.setActionType(ActionType.valueOf("CREATED_TABLE"));
//        activity.setMessage("Table created by " + user.getMobileNumber());
//        activity.setTimestamp(LocalDateTime.now());
//        activityRepository.save(activity);
//
//        // Update user table creation count
//        user.setTableCreatedCount(user.getTableCreatedCount() + 1);
//        signupRepository.save(user);
//
//        return table;
//    }
@Transactional
public TableEntityDTO createTable(TableCreationDTO request) {
    Long id = loggedInUserUtil.getCurrentUser().getId();; // Hardcoded temporarily; ideally pass from controller
    Signup user = signupRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));

    // 1️⃣ Fetch active subscription for this user
    UserSubscription activeSubscription = userSubscriptionRepository
            .findFirstByUserIdAndIsActiveTrueOrderByEndDateDesc(id)
            .orElseThrow(() -> new RuntimeException("Active subscription required to create table"));

    // 2️⃣ Validate subscription period
    if (activeSubscription.getEndDate().isBefore(LocalDateTime.now())) {
        throw new RuntimeException("Subscription expired. Please renew your plan.");
    }

    // 3️⃣ Get plan details
    SubscriptionPlan plan = activeSubscription.getPlan();

    // 4️⃣ Check how many tables user has already created
    int createdCount = tableRepository.countByCreatedById(id);
    if (createdCount >= plan.getMaxTableCreation()) {
        throw new RuntimeException("Table creation limit reached for your subscription plan");
    }

    // 5️⃣ Create table entity
    TableEntity table = new TableEntity();
    table.setCreatedBy(user);
    table.setDescription(request.getDescription());
    table.setMaxMembers(request.getMaxMembers());
    table.setTheme(request.getTheme());
    table.setAboutEvent(request.getAboutEvent());
    table.setVenueName(request.getVenueName());
    table.setVenueType(request.getVenueType());
    table.setVenueAddress(request.getVenueAddress());
    table.setCity(request.getCity());
    table.setState(request.getState());
    assert request.getLatitude() != null;
    table.setLatitude(new BigDecimal(request.getLatitude()));
    assert request.getLongitude() != null;
    table.setLongitude(new BigDecimal(request.getLongitude()));
    table.setEventDate(request.getEventDate());
    assert request.getEventTime() != null;
    table.setEventTime(LocalTime.parse(request.getEventTime(), DateTimeFormatter.ofPattern("HH:mm:ss")));
    table.setGenderPreference(request.getGenderPreference());
//    table.setSplitExpense(request.getSplitExpense() != null ? request.getSplitExpense() : false);
    table.setTableImageUrl(request.getTableImageUrl());
    table.setIsPremium(request.getIsPremium() != null ? request.getIsPremium() : false);
    table.setCreatedAt(LocalDateTime.now());
    tableRepository.save(table);

    // 6️⃣ Add creator as member
    table.getMembers().add(user);

    // 7️⃣ Log table activity
    TableActivity activity = new TableActivity();
    activity.setTable(table);
    activity.setUser(user);
    activity.setActionType(ActionType.valueOf("CREATED_TABLE"));
    activity.setMessage("Table created by " + user.getMobileNumber());
    activity.setTimestamp(LocalDateTime.now());
    activityRepository.save(activity);

    // 8️⃣ Update user’s usage (optional, if tracking table creation)
    // Example: increment a `createdTables` counter in usage table
    UserSubscriptionUsage usage = userSubscriptionUsageRepository
            .findFirstByUserIdAndPlanIdOrderByDateDesc(user.getId(), plan.getId())
            .orElse(new UserSubscriptionUsage());
    usage.setUser(user);
    usage.setPlan(plan);
    usage.setDate(LocalDate.now());
    usage.setUsedRightSwipes(usage.getUsedRightSwipes() == null ? 0 : usage.getUsedRightSwipes());
    userSubscriptionUsageRepository.save(usage);

    return tableEntityMapper.toDto(table);
}

    // ✅ READ (GET ALL)
//    @Transactional(readOnly = true)
//    public List<TableEntityDTO> getAllTables() {
//        return tableRepository.findByIsActiveTrueOrderByCreatedAtDesc()
//                .stream()
//                .map(tableEntityMapper::toDto)
//                .collect(Collectors.toList());
//    }
    @Transactional(readOnly = true)
    public Page<TableEntityDTO> filterTables(
            String city,
            String state,
            String venueType,
            String theme,
            String genderPreference,
            Boolean isPremium,
            LocalDate fromDate,
            LocalDate toDate,
            String search,
            Pageable pageable
    ) {
        Specification<TableEntity> spec = TableSpecification.getTables(
                city, state, venueType, theme, genderPreference, isPremium, fromDate, toDate, search
        );

        Page<TableEntity> tablePage = tableRepository.findAll(spec, pageable);

        return tablePage.map(tableEntityMapper::toDto);
    }

    // ✅ READ (GET BY ID)
    @Transactional(readOnly = true)
    public TableEntityDTO getTableById(Integer id) {
        return tableRepository.findById(Long.valueOf(id))
                .filter(TableEntity::getIsActive)
                .map(tableEntityMapper::toDto)
                .orElse(null);
    }

    // ✅ UPDATE
    @Transactional
    public TableEntityDTO updateTable(Integer id, TableCreationDTO dto) {
        Optional<TableEntity> optionalTable = tableRepository.findById(Long.valueOf(id));
        if (optionalTable.isEmpty()) return null;

        TableEntity table = optionalTable.get();

        table.setDescription(dto.getDescription());
        table.setMaxMembers(dto.getMaxMembers());
        table.setTheme(dto.getTheme());
        table.setAboutEvent(dto.getAboutEvent());
        table.setVenueName(dto.getVenueName());
        table.setVenueType(dto.getVenueType());
        table.setVenueAddress(dto.getVenueAddress());
        table.setCity(dto.getCity());
        table.setState(dto.getState());
        assert dto.getLatitude() != null;
        table.setLatitude(new BigDecimal(dto.getLatitude()));
        assert dto.getLongitude() != null;
        table.setLongitude(new BigDecimal(dto.getLongitude()));
        table.setEventDate(dto.getEventDate());
        assert dto.getEventTime() != null;
        table.setEventTime(LocalTime.parse(dto.getEventTime(), DateTimeFormatter.ofPattern("HH:mm:ss")));
        table.setGenderPreference(dto.getGenderPreference());
//        table.setSplitExpense(Boolean.TRUE.equals(dto.getSplitExpense()));
        table.setTableImageUrl(dto.getTableImageUrl());
        table.setIsPremium(Boolean.TRUE.equals(dto.getIsPremium()));
        table.setUpdatedAt(LocalDateTime.now());

        tableRepository.save(table);

        // Log update activity
        TableActivity activity = new TableActivity();
        activity.setTable(table);
        activity.setUser(table.getCreatedBy());
        activity.setActionType(ActionType.UPDATED_TABLE);
        activity.setMessage("Table updated by " + table.getCreatedBy().getMobileNumber());
        activity.setTimestamp(LocalDateTime.now());
        activityRepository.save(activity);

        return tableEntityMapper.toDto(table);
    }

    // ✅ DELETE
    @Transactional
    public boolean deleteTable(Integer id) {
        Optional<TableEntity> optionalTable = tableRepository.findById(Long.valueOf(id));
        if (optionalTable.isEmpty()) return false;

        TableEntity table = optionalTable.get();
        table.setIsActive(false);
        table.setUpdatedAt(LocalDateTime.now());
        tableRepository.save(table);

        TableActivity activity = new TableActivity();
        activity.setTable(table);
        activity.setUser(table.getCreatedBy());
        activity.setActionType(ActionType.DELETED_TABLE);
        activity.setMessage("Table deleted by " + table.getCreatedBy().getMobileNumber());
        activity.setTimestamp(LocalDateTime.now());
        activityRepository.save(activity);

        return true;
    }
}

