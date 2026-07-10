package com.yaman.FocusLog.repository;

import com.yaman.FocusLog.model.StatisticReport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StatisticReportRepository extends JpaRepository<StatisticReport, Long> {
    List<StatisticReport> findByUserId(Long userId);
}
