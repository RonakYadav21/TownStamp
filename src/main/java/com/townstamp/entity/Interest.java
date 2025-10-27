package com.townstamp.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@Table(name = "interest")
public class Interest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @Column(name = "adventure_travels", columnDefinition = "text")
    private String adventureTravels;

    @Column(name = "lifestyle_personalities", columnDefinition = "text")
    private String lifestylePersonalities;

    @Column(name = "sports_fitness", columnDefinition = "text")
    private String sportsFitness;
}
