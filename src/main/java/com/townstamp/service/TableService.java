package com.townstamp.service;

import com.townstamp.entity.*;
import com.townstamp.entityDTO.TableCreationDTO;
import com.townstamp.enums.ActionType;
import com.townstamp.repository.*;
import java.math.BigDecimal;

import com.townstamp.util.LoggedInUserUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Service
public class TableService {

    private final signupRepository signupRepository;
    private final TableEntityRepository tableRepository;
    private final TableActivityRepository activityRepository;
    private final LoggedInUserUtil loggedInUserUtil;

    public TableService(signupRepository signupRepository,
                        TableEntityRepository tableRepository,
                        TableActivityRepository activityRepository,
                        LoggedInUserUtil loggedInUserUtil) {
        this.signupRepository = signupRepository;
        this.tableRepository = tableRepository;
        this.activityRepository = activityRepository;
        this.loggedInUserUtil = loggedInUserUtil;
    }

    @Transactional
    public TableEntity createTable(TableCreationDTO request) {
        Long id = loggedInUserUtil.getCurrentUser().getId();
        Signup user = signupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate subscription and table creation limit
        Subscription subscription = user.getSubscription();
        if(subscription == null)
            throw new RuntimeException("Active subscription required to create table");

        if(user.getTableCreatedCount() >= subscription.getMaxTableCreation())
            throw new RuntimeException("Table creation limit reached for your subscription");

        // Create table entity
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
        // Assuming request.getEventTime() returns a String like "20:00:00"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        assert request.getEventTime() != null;
        table.setEventTime(LocalTime.parse(request.getEventTime(), formatter));
        table.setGenderPreference(request.getGenderPreference());
        table.setSplitExpense(request.getSplitExpense() != null ? request.getSplitExpense() : false);
        table.setTableImageUrl(request.getTableImageUrl());
        table.setIsPremium(request.getIsPremium() != null ? request.getIsPremium() : false);
        table.setCreatedAt(LocalDateTime.now());
        tableRepository.save(table);

        // Add creator as a member
        table.getMembers().add(user);

        // Log table activity
        TableActivity activity = new TableActivity();
        activity.setTable(table);
        activity.setUser(user);
        activity.setActionType(ActionType.valueOf("CREATED_TABLE"));
        activity.setMessage("Table created by " + user.getMobileNumber());
        activity.setTimestamp(LocalDateTime.now());
        activityRepository.save(activity);

        // Update user table creation count
        user.setTableCreatedCount(user.getTableCreatedCount() + 1);
        signupRepository.save(user);

        return table;
    }
}

