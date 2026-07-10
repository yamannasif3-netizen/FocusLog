package com.yaman.FocusLog.repository;

import com.yaman.FocusLog.model.ProgressEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgressEntryRepository extends JpaRepository<ProgressEntry, Long> {
    List<ProgressEntry> findByGoalId(Long goalId);
}
