package com.townstamp.entity;
import com.townstamp.enums.MessageType;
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
@Table(name = "table_chat_message")
@Getter
@Setter
@NoArgsConstructor
public class TableMessage {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="session_id", nullable=false)
    private TableChatSession session;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="sender_id", nullable=false)
    private Signup sender;

    @Enumerated(EnumType.STRING) @Column(name="type") private MessageType type = MessageType.TEXT;

    @Column(name="text", length=2000) private String text;
    @Column(name="created_at") private LocalDateTime createdAt = LocalDateTime.now();
    @Column(name="is_system") private Boolean isSystem = false;
}

