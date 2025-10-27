package com.townstamp.entity;

import com.townstamp.enums.Occupation;
import com.townstamp.enums.RelationshipStatus;
import com.townstamp.enums.Religion;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "user_profile")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(name = "dob", nullable = false)
    private LocalDate dob;

    @Column(nullable = false)
    private String gender;

    @Enumerated(EnumType.STRING)
    private Occupation occupation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Religion religion;

    @Enumerated(EnumType.STRING)
    @Column(name = "relationship_status")
    private RelationshipStatus relationshipStatus;

    private double height;

    private double weight ;

    @Column(nullable = false)
    private String about;

    @Column(name = "profile_photo" ,nullable = true)
    private String profilePhoto;

    @Column(name = "background_photo" ,nullable = true)
    private String backgroundPhoto;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}

