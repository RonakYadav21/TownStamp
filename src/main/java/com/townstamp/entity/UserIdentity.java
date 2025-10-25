package com.townstamp.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "user_identity")
public class UserIdentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @Column(name = "aadhar_url")
    private String aadharUrl;

    @Column(name = "face_image_url")
    private String faceImageUrl;

    @Column(name = "voice_recording_url")
    private String voiceRecordingUrl;
    
    
}
