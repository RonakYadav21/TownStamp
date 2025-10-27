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
@Table(name = "table_lock_audit")
@Getter
@Setter
@NoArgsConstructor
public class TableLockAudit {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="table_id", nullable=false)
    private TableEntity table;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="session_id", nullable=false)
    private TableChatSession session;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="locked_by", nullable=false)
    private Signup lockedBy;

    @Column(name="locked_at") private LocalDateTime lockedAt = LocalDateTime.now();
    @Column(name="reason", length=500) private String reason;
}

