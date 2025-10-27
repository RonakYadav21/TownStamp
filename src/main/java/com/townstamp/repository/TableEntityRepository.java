package com.townstamp.repository;

import com.townstamp.entity.TableEntity;
import com.townstamp.entity.Signup;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TableEntityRepository extends JpaRepository<TableEntity, Long> {

    List<TableEntity> findByCreatedBy(Signup createdBy);

    List<TableEntity> findByIsActiveTrue();

    int countByCreatedById(Long userId);

    List<TableEntity> findByIsActiveTrueOrderByCreatedAtDesc();

    Page<TableEntity> findAll(Specification<TableEntity> spec, Pageable pageable);
}

