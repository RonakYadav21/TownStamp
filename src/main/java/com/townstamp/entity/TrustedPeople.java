package com.townstamp.entity;

import com.townstamp.enums.Relation;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "trusted_people")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrustedPeople {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Jis user ne ye trusted person add kiya hai
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;  // user entity (logged-in user)

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = false)
    private String phone;

    @Column(nullable = false)
    private String gender;


    @Column(nullable = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Relation relation; // e.g. Friend, Parent, Colleague

}
