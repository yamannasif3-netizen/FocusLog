package com.yaman.FocusLog.controller;

import com.yaman.FocusLog.dto.GoalRequest;
import com.yaman.FocusLog.model.Goal;
import com.yaman.FocusLog.repository.GoalRepository;
import com.yaman.FocusLog.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
@CrossOrigin
public class GoalController {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/user/{userId}")
    public List<Goal> getGoalsByUser(@PathVariable Long userId) {
        return goalRepository.findByUserId(userId);
    }

    @PostMapping
    public ResponseEntity<?> createGoal(@RequestBody GoalRequest request) {
        if (request.getUserId() == null) {
            return ResponseEntity.badRequest().body(new MessageResponse("User ID ist erforderlich"));
        }
        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Titel ist erforderlich"));
        }

        Goal goal = new Goal();
        goal.setUserId(request.getUserId());
        goal.setTitle(request.getTitle().trim());
        goal.setDescription(request.getDescription());
        goal.setCategory(request.getCategory());
        goal.setTargetDate(request.getTargetDate());

        goalRepository.save(goal);
        return ResponseEntity.ok(new MessageResponse("Ziel erfolgreich erstellt"));
    }

    @PutMapping("/{goalId}")
    public ResponseEntity<?> updateGoal(@PathVariable Long goalId, @RequestBody GoalRequest request) {
        Goal goal = goalRepository.findById(goalId)
                .orElse(null);

        if (goal == null) {
            return ResponseEntity.notFound().build();
        }

        if (request.getTitle() == null || request.getTitle().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(new MessageResponse("Titel ist erforderlich"));
        }

        goal.setTitle(request.getTitle().trim());
        goal.setDescription(request.getDescription());
        goal.setCategory(request.getCategory());
        goal.setTargetDate(request.getTargetDate());

        goalRepository.save(goal);
        return ResponseEntity.ok(new MessageResponse("Ziel erfolgreich aktualisiert"));
    }

    @DeleteMapping("/{goalId}")
    public ResponseEntity<?> deleteGoal(@PathVariable Long goalId) {
        if (!goalRepository.existsById(goalId)) {
            return ResponseEntity.notFound().build();
        }

        // Rule: When a goal is deleted, delete tasks associated with it
        taskRepository.deleteByGoalId(goalId);

        goalRepository.deleteById(goalId);
        return ResponseEntity.ok(new MessageResponse("Ziel erfolgreich gelöscht"));
    }

    public static class MessageResponse {
        private String message;
        public MessageResponse(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}
