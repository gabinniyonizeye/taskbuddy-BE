package com.taskbuddy.api.dto;

import lombok.Data;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private String status;
    private String priority;
    private String category;
    private String dueDate;
}
