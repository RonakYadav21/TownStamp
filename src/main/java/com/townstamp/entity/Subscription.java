package com.townstamp.entity;

import com.townstamp.enums.SubscriptionPlan;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "subscription")
@Getter
@Setter
@NoArgsConstructor
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private Signup user;

    @Enumerated(EnumType.STRING)
    @Column(name = "plan_name")
    private SubscriptionPlan planName;
    private BigDecimal price;
    private Integer durationInDays;
    private Integer maxRightSwipes;

    @Column(nullable = false)
    private Boolean canLeftSwipe = false;

    private Integer maxTableCreation;

    @Column(nullable = false)
    private Boolean canSeeWhoFollowed = false;

    private String featureUnlocks;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
