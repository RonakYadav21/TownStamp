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
