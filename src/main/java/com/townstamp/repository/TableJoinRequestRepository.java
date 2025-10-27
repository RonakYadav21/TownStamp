package com.townstamp.repository;

import com.townstamp.entity.TableJoinRequest;
import com.townstamp.enums.JoinRequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TableJoinRequestRepository extends JpaRepository<TableJoinRequest,Long> {
    List<TableJoinRequest> findByTableIdAndStatus(Long tableId, JoinRequestStatus status);
    long countByTableIdAndStatus(Long tableId, JoinRequestStatus status);
    boolean existsByTableIdAndRequesterIdAndStatus(Long tableId, Long requesterId, com.townstamp.enums.JoinRequestStatus status);
}
