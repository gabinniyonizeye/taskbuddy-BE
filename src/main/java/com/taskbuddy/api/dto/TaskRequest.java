package com.taskbuddy.api.dto;

import com.taskbuddy.api.model.enums.Priority;
import com.taskbuddy.api.model.enums.Status;
import lombok.Data;

@Data
public class TaskRequest {
    private String title;
    private String description;
    private Status status;
    private Priority priority;
    private String category;
    private String dueDate;
}
