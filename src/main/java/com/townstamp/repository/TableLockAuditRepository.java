package com.townstamp.repository;

import com.townstamp.entity.TableLockAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableLockAuditRepository extends JpaRepository<TableLockAudit,Long> {}
