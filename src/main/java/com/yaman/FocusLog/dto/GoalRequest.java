package com.yaman.FocusLog.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class GoalRequest {
    private Long userId;
    private String title;
    private String description;
    private String category;
    private LocalDate targetDate;
}
