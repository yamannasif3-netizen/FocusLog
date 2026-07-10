package com.yaman.FocusLog.repository;

import com.yaman.FocusLog.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByGoalId(Long goalId);
    
    @Transactional
    void deleteByGoalId(Long goalId);
}
