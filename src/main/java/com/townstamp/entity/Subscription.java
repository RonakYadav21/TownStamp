package com.townstamp.entity;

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

    @ManyToOne
    @JoinColumn(name = "plan_id", nullable = false)
    private SubscriptionPlan plan;

    private BigDecimal price;
    @Column(name = "duration_in_days")
    private Integer durationInDays;
    @Column(name = "max_right_swipes")
    private Integer maxRightSwipes;

    @Column(name = "can_left_swipe", nullable = false)
    private Boolean canLeftSwipe = false;
    @Column(name = "max_table_creation")
    private Integer maxTableCreation;

    @Column(name = "can_see_who_followed", nullable = false)
    private Boolean canSeeWhoFollowed = false;
    @Column(name = "feature_unlocks")
    private String featureUnlocks;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
