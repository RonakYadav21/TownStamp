package com.townstamp.repository;

import com.townstamp.entity.Report;
import com.townstamp.entity.Signup;
import com.townstamp.enums.ReportStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findByReportedByUser(Signup user);

    List<Report> findByStatus(ReportStatus status);
}

