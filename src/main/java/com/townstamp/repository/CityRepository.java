package com.townstamp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.townstamp.entity.CityRegistry;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface CityRepository extends JpaRepository<CityRegistry, Long> {
//    Optional<Cities> findByCityNameIgnoreCase(String cityName);
//    boolean existsByCityNameIgnoreCase(String cityName);
//}
}