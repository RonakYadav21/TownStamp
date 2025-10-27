package com.townstamp.entity;
import com.townstamp.enums.InviteSource;
import com.townstamp.enums.JoinRequestStatus;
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
@Table(name = "table_join_request")
@Getter
@Setter
@NoArgsConstructor
public class TableJoinRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="table_id", nullable=false)
    private TableEntity table;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name="requester_id", nullable=false)
    private Signup requester;

    @Column(name="requested_at") private LocalDateTime requestedAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING) @Column(name="status") private JoinRequestStatus status = JoinRequestStatus.PENDING;

    @Column(name="response_at") private LocalDateTime responseAt;
    @Column(name="message", length=500) private String message;

    @Enumerated(EnumType.STRING) @Column(name="source") private InviteSource source = InviteSource.MANUAL;
}

