package com.yaman.FocusLog.controller;

import com.yaman.FocusLog.dto.StatisticResponse;
import com.yaman.FocusLog.service.StatisticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/statistics")
@CrossOrigin
public class StatisticController {

    @Autowired
    private StatisticService statisticService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getStatistics(@PathVariable Long userId) {
        try {
            StatisticResponse response = statisticService.getStatisticsByUserId(userId);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorMessage(e.getMessage()));
        }
    }

    @PostMapping("/generate/{userId}")
    public ResponseEntity<?> generateReport(@PathVariable Long userId) {
        try {
            StatisticResponse response = statisticService.generateReport(userId);
            return ResponseEntity.ok(new ReportResponse("Statistikbericht erfolgreich erstellt", response));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ErrorMessage(e.getMessage()));
        }
    }

    public static class ErrorMessage {
        private String message;
        public ErrorMessage(String message) { this.message = message; }
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }

    public static class ReportResponse {
        private String message;
        private StatisticResponse statistics;

        public ReportResponse(String message, StatisticResponse statistics) {
            this.message = message;
            this.statistics = statistics;
        }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }

        public StatisticResponse getStatistics() { return statistics; }
        public void setStatistics(StatisticResponse statistics) { this.statistics = statistics; }
    }
}
