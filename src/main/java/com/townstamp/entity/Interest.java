package com.townstamp.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Entity
@Data
@Getter
@Setter
public class Interest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @Column(columnDefinition = "text") // PostgreSQL me jsonb nahi, simple text
    private String adventureTravels;  // store as comma-separated string

    @Column(columnDefinition = "text")
    private String lifestylePersonalities;

    @Column(columnDefinition = "text")
    private String sportsFitness;

}
