package com.taskbuddy.api.model;

import com.taskbuddy.api.model.enums.Priority;
import com.taskbuddy.api.model.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tasks")
public class Task {

    @Id
    private String id;

    private String title;
    private String description;
    private Status status = Status.TODO;
    private Priority priority = Priority.MEDIUM;
    private String category = "Personal";
    private String dueDate;
    private String ownerId;
    private LocalDateTime createdAt = LocalDateTime.now();
}
