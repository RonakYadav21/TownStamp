package com.townstamp.repository;

import com.townstamp.entity.TableEntity;
import com.townstamp.entity.Signup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableEntityRepository extends JpaRepository<TableEntity, Long> {

    List<TableEntity> findByCreatedBy(Signup createdBy);

    List<TableEntity> findByIsActiveTrue();

    int countByCreatedById(Long userId);
}

