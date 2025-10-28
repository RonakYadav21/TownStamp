package com.townstamp.repository;

import com.townstamp.entity.TrustedPeople;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrustedPeopleRepository extends JpaRepository<TrustedPeople, Long> {
    List<TrustedPeople> findByUserId(Long userId);
}
