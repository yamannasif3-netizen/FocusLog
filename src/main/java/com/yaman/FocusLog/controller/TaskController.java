package com.yaman.FocusLog.controller;

import com.yaman.FocusLog.dto.TaskRequest;
import com.yaman.FocusLog.model.Goal;
import com.yaman.FocusLog.model.Task;
import com.yaman.FocusLog.repository.GoalRepository;
import com.yaman.FocusLog.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private GoalRepository goalRepository;

    @GetMapping("/goal/{goalId}")
    public List<Task> getTasksByGoal(@PathVariable Long goalId) {
        return taskRepository.findByGoalId(goalId);
    }

    @GetMapping("/user/{userId}")
    public List<Task> getTasksByUser(@PathVariable Long userId) {
        List<Goal> goals = goalRepository.findByUserId(userId);
        List<Task> allTasks = new ArrayList<>();
        for (Goal goal : goals) {
            allTasks.addAll(taskRepository.findByGoalId(goal.getId()));
        }
        return allTasks;
    }

    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody TaskRequest request) {
        if (request.getGoalId() == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("Goal ID ist erforderlich"));
        }
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Aufgabentitel ist erforderlich"));
        }

        Task task = new Task();
        task.setGoalId(request.getGoalId());
        task.setTitle(request.getTitle().trim());
        task.setPriority(request.getPriority() != null ? request.getPriority() : "MEDIUM");
        task.setStatus("OPEN");
        task.setDueDate(request.getDueDate());

        taskRepository.save(task);
        return ResponseEntity.ok(new MessageResponse("Aufgabe erfolgreich erstellt"));
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<?> updateTask(@PathVariable Long taskId, @RequestBody TaskRequest request) {
        Task task = taskRepository.findById(taskId).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Aufgabentitel ist erforderlich"));
        }

        task.setTitle(request.getTitle().trim());
        task.setPriority(request.getPriority() != null ? request.getPriority() : "MEDIUM");
        task.setDueDate(request.getDueDate());

        taskRepository.save(task);
        return ResponseEntity.ok(new MessageResponse("Aufgabe erfolgreich aktualisiert"));
    }

    @PutMapping("/{taskId}/done")
    public ResponseEntity<?> markTaskAsDone(@PathVariable Long taskId) {
        Task task = taskRepository.findById(taskId).orElse(null);
        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        task.setStatus("DONE");
        task.setCompletedAt(LocalDateTime.now());
        taskRepository.save(task);

        return ResponseEntity.ok(new MessageResponse("Aufgabe wurde erledigt"));
    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<?> deleteTask(@PathVariable Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            return ResponseEntity.notFound().build();
        }
        taskRepository.deleteById(taskId);
        return ResponseEntity.ok(new MessageResponse("Aufgabe erfolgreich gelöscht"));
    }

    public static class MessageResponse {
        private String message;
        public MessageResponse(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
