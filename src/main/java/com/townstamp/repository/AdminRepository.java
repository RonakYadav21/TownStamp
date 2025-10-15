package com.townstamp.repository;


import com.townstamp.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long> {

    Optional<Admin> findByPhoneNo(String phoneNo);

    boolean existsByPhoneNo(String phoneNo);
}
