package com.townstamp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "table_entity")
@Getter
@Setter
@NoArgsConstructor
public class TableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Creator (Owner of the table) */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private Signup createdBy;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "max_members")
    private Integer maxMembers = 2; // Matches ALTER COLUMN default

    @Column(name = "is_active")
    private Boolean isActive = true;

    /** System Fields */
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    /** Event Details */
    @Column(name = "theme", length = 100)
    private String theme;

    @Column(name = "about_event", columnDefinition = "TEXT")
    private String aboutEvent;

    /** Venue Details */
    @Column(name = "venue_name", length = 100)
    private String venueName;

    @Column(name = "venue_type", length = 50)
    private String venueType;

    @Column(name = "venue_address", length = 255)
    private String venueAddress;

    @Column(name = "city", length = 100)
    private String city;

    @Column(name = "state", length = 100)
    private String state;

    @Column(name = "latitude", precision = 10, scale = 6)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 6)
    private BigDecimal longitude;

    /** Event Date & Time */
    @Column(name = "event_date")
    private LocalDate eventDate;

    @Column(name = "event_time")
    private LocalTime eventTime;

    /** Restrictions & Settings */
    @Column(name = "gender_preference", length = 20)
    private String genderPreference;

//    @Column(name = "split_expense")
//    private Boolean splitExpense = false;

    @Column(name = "table_image_url", length = 255)
    private String tableImageUrl;

    @Column(name = "is_premium")
    private Boolean isPremium = false;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "table_members",
            joinColumns = @JoinColumn(name = "table_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<Signup> members = new ArrayList<>();

    @OneToMany(mappedBy = "table", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TableInvite> invites = new ArrayList<>();

    @OneToMany(mappedBy = "table", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TableActivity> activities = new ArrayList<>();
}

