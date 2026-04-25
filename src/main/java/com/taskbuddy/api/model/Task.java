package com.taskbuddy.api.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "tasks")
public class Task {

    @Id
    private String id;

    private String title;
    private String description;
    private String status = "TODO";       // TODO, IN_PROGRESS, DONE
    private String priority = "MEDIUM";   // LOW, MEDIUM, HIGH
    private String category = "Personal";
    private String dueDate;
    private String ownerId;
    private LocalDateTime createdAt = LocalDateTime.now();
}
