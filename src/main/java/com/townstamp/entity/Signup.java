package com.townstamp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.townstamp.enums.UserVerificationStatus;

@Data
@Getter
@Setter
@Entity
@Table(name = "signup")
public class Signup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digits")
    @Column(name = "mobile_number", unique = true, nullable = false)
    private String mobileNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", nullable = false)
    private UserVerificationStatus verificationStatus = UserVerificationStatus.PENDING;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Subscription subscription;

    @OneToMany(mappedBy = "createdBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TableEntity> createdTables = new ArrayList<>();

    @ManyToMany(mappedBy = "members", fetch = FetchType.LAZY)
    private List<TableEntity> joinedTables = new ArrayList<>();

    @OneToMany(mappedBy = "invitedBy", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TableInvite> sentInvites = new ArrayList<>();

    @OneToMany(mappedBy = "invitedUser", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TableInvite> receivedInvites = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<TableActivity> tableActivities = new ArrayList<>();

    @OneToMany(mappedBy = "reportedByUser", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Report> reports = new ArrayList<>();

    @Column(name = "swipe_count")
    private Integer swipeCount = 0;

    @Column(name = "table_created_count")
    private Integer tableCreatedCount = 0;

    @Column(name = "last_swipe_reset")
    private LocalDateTime lastSwipeReset;

    @Column(name = "last_active")
    private LocalDateTime lastActive;

    @Column(name = "role", length = 50, nullable = false)
    private String role = "USER";

    /** ✅ FOLLOW SYSTEM RELATIONSHIPS **/

    // users this user is following
    @OneToMany(mappedBy = "follower", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Follow> followingList = new ArrayList<>();

    // users following this user
    @OneToMany(mappedBy = "following", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Follow> followersList = new ArrayList<>();
}
