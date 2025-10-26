package com.townstamp.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "table_voice_note")
@Getter
@Setter
@NoArgsConstructor
public class TableVoiceNote {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="session_id", nullable=false)
    private TableChatSession session;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="user_id", nullable=false)
    private Signup user;

    @Column(name="url", length = 1000) private String url;
    @Column(name="duration_sec") private Integer durationSec;
    @Column(name="uploaded_at") private LocalDateTime uploadedAt = LocalDateTime.now();
}

