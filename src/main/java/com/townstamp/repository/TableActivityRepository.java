package com.townstamp.repository;

import com.townstamp.entity.TableActivity;
import com.townstamp.entity.TableEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TableActivityRepository extends JpaRepository<TableActivity, Long> {

    List<TableActivity> findByTableOrderByTimestampDesc(TableEntity table);
}
