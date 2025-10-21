package com.townstamp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;

@Entity
@Table(name = "subscription_plan")
@Getter
@Setter
@NoArgsConstructor
public class SubscriptionPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "plan_name", unique = true, nullable = false)
    private String planName;

    private BigDecimal price;

    @Column(name = "duration_in_days")
    private Integer durationInDays;

    @Column(name = "max_right_swipes")
    private Integer maxRightSwipes;

    @Column(name = "max_left_swipes")
    private Integer maxLeftSwipes;

    @Column(name = "max_table_creation")
    private Integer maxTableCreation;

    @Column(name = "can_left_swipe")
    private Boolean canLeftSwipe = false;

    @Column(name = "can_see_who_followed")
    private Boolean canSeeWhoFollowed = false;

    @Column(name = "feature_unlocks", length = 500)
    private String featureUnlocks;

    @Column(name = "is_active")
    private Boolean isActive = true;
}

