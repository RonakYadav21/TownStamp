package com.townstamp.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "user_subscription_usage")
@Getter
@Setter
@NoArgsConstructor
public class UserSubscriptionUsage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @ManyToOne
    @JoinColumn(name = "plan_id", nullable = false)
    private SubscriptionPlan plan;
    @Column(name = "used_right_swipes")
    private Integer usedRightSwipes = 0;
    @Column(name = "used_left_swipes")
    private Integer usedLeftSwipes = 0;

    private LocalDate date = LocalDate.now();
}

