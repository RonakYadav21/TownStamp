package com.townstamp.repository;

import com.townstamp.entity.TableUserReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface TableUserReservationRepository extends JpaRepository<TableUserReservation,Long> {
    boolean existsByUserIdAndDateAndHourSlot(Long userId, LocalDate date, Integer hourSlot);
}
