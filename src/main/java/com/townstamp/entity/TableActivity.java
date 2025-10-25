package com.townstamp.entity;

import com.townstamp.enums.ActionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "table_activity")
@Getter
@Setter
@NoArgsConstructor
public class TableActivity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "table_id", nullable = false)
    private TableEntity table;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Signup user;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type")
    private ActionType actionType;
    private String message;

    @Column(name = "timestamp")
    private LocalDateTime timestamp = LocalDateTime.now();
}

