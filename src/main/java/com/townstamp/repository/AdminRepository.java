package com.townstamp.repository;


import com.townstamp.entity.Admin;
import com.townstamp.enums.AdminStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByPhoneNo(String phoneNo);
    List<Admin> findByStatus(AdminStatus status);

    boolean existsByPhoneNo(String phoneNo);
}
