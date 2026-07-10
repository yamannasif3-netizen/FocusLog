package com.yaman.FocusLog.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatisticResponse {
    private Integer totalGoals;
    private Integer openTasks;
    private Integer completedTasks;
    private Integer overallProgress;
    private String recommendation;
}
