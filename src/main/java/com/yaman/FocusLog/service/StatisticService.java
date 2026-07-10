package com.yaman.FocusLog.service;

import com.yaman.FocusLog.dto.StatisticResponse;
import com.yaman.FocusLog.model.Goal;
import com.yaman.FocusLog.model.Task;
import com.yaman.FocusLog.model.StatisticReport;
import com.yaman.FocusLog.repository.GoalRepository;
import com.yaman.FocusLog.repository.TaskRepository;
import com.yaman.FocusLog.repository.StatisticReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatisticService {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private StatisticReportRepository statisticReportRepository;

    public StatisticResponse getStatisticsByUserId(Long userId) {
        List<Goal> goals = goalRepository.findByUserId(userId);
        int totalGoals = goals.size();
        int openTasks = 0;
        int completedTasks = 0;

        for (Goal goal : goals) {
            List<Task> tasks = taskRepository.findByGoalId(goal.getId());
            for (Task task : tasks) {
                if ("DONE".equalsIgnoreCase(task.getStatus())) {
                    completedTasks++;
                } else {
                    openTasks++;
                }
            }
        }

        int totalTasks = openTasks + completedTasks;
        int overallProgress = totalTasks == 0 ? 0 : (completedTasks * 100) / totalTasks;

        String recommendation;
        if (overallProgress > 70) {
            recommendation = "Sehr guter Fortschritt. Weiter so!";
        } else if (overallProgress >= 40) {
            recommendation = "Guter Anfang, arbeite weiter an offenen Aufgaben.";
        } else {
            recommendation = "Du solltest zuerst die wichtigsten offenen Aufgaben erledigen.";
        }

        return new StatisticResponse(totalGoals, openTasks, completedTasks, overallProgress, recommendation);
    }

    public StatisticResponse generateReport(Long userId) {
        StatisticResponse stats = getStatisticsByUserId(userId);

        StatisticReport report = new StatisticReport();
        report.setUserId(userId);
        report.setTotalGoals(stats.getTotalGoals());
        report.setOpenTasks(stats.getOpenTasks());
        report.setCompletedTasks(stats.getCompletedTasks());
        report.setOverallProgress(stats.getOverallProgress());
        report.setRecommendation(stats.getRecommendation());

        statisticReportRepository.save(report);

        return stats;
    }
}
