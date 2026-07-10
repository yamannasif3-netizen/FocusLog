package com.yaman.FocusLog.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskRequest {
    private Long goalId;
    private String title;
    private String priority;
    private LocalDate dueDate;
}
