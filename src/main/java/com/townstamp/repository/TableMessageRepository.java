package com.townstamp.repository;

import com.townstamp.entity.TableMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableMessageRepository extends JpaRepository<TableMessage,Long> {}
