package com.townstamp.entity;
import com.townstamp.enums.ChatSessionStatus;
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
@Getter
@Setter
@NoArgsConstructor
@Table(name = "table_chat_session",
        indexes = {@Index(name="idx_table_session", columnList = "table_id")})
public class TableChatSession {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="table_id", nullable=false)
    private TableEntity table;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="creator_id", nullable=false)
    private Signup creator;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="joiner_id", nullable=false)
    private Signup joiner;

    @Column(name="started_at") private LocalDateTime startedAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING) @Column(name="status") private ChatSessionStatus status = ChatSessionStatus.ACTIVE;

    @Column(name="creator_voice_uploaded") private Boolean creatorVoiceUploaded = false;
    @Column(name="joiner_voice_uploaded") private Boolean joinerVoiceUploaded = false;

    @Column(name="creator_messages_sent") private Integer creatorMessagesSent = 0;
    @Column(name="joiner_messages_sent") private Integer joinerMessagesSent = 0;

    @Column(name="locked_at") private LocalDateTime lockedAt;
}

