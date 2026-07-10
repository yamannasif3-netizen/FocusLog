package com.yaman.FocusLog.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "statistic_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "total_goals", nullable = false)
    private Integer totalGoals;

    @Column(name = "open_tasks", nullable = false)
    private Integer openTasks;

    @Column(name = "completed_tasks", nullable = false)
    private Integer completedTasks;

    @Column(name = "overall_progress", nullable = false)
    private Integer overallProgress;

    @Column(columnDefinition = "TEXT")
    private String recommendation;

    @Column(name = "generated_at", nullable = false, updatable = false)
    private LocalDateTime generatedAt;

    @PrePersist
    protected void onCreate() {
        this.generatedAt = LocalDateTime.now();
    }
}
