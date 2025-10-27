package com.townstamp.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "table_user_reservation", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id","date","hour_slot"})
})
public class TableUserReservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;

    @ManyToOne @JoinColumn(name="user_id", nullable=false) private Signup user;
    @Column(name="date", nullable=false) private LocalDate date;
    @Column(name="hour_slot", nullable=false) private Integer hourSlot; // e.g. 18 for 6PM
    @ManyToOne @JoinColumn(name="session_id", nullable = false) private TableChatSession session;
    @Column(name="created_at") private LocalDateTime createdAt = LocalDateTime.now();
}

