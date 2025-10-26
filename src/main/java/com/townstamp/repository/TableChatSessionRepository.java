package com.townstamp.repository;

import com.townstamp.entity.TableChatSession;
import com.townstamp.entity.TableEntity;
import com.townstamp.enums.ChatSessionStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TableChatSessionRepository extends JpaRepository<TableChatSession,Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from TableChatSession c where c.table.id = :tableId and c.status = 'ACTIVE'")
    Optional<TableChatSession> findActiveByTableForUpdate(@Param("tableId") Long tableId);
    Optional<TableChatSession> findById(Long id);
    long countByTableAndStatusIn(TableEntity table, List<ChatSessionStatus> statuses);
}
