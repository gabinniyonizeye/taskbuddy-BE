package com.taskbuddy.api.service;

import com.taskbuddy.api.dto.TaskRequest;
import com.taskbuddy.api.model.Task;
import com.taskbuddy.api.model.User;
import com.taskbuddy.api.model.enums.Priority;
import com.taskbuddy.api.model.enums.Status;
import com.taskbuddy.api.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public List<Task> getTasks(User user, String status) {
        if (status != null && !status.isBlank()) {
            Status s = Status.valueOf(status.toUpperCase());
            return taskRepository.findByOwnerIdAndStatus(user.getId(), s);
        }
        return taskRepository.findByOwnerId(user.getId());
    }

    public Task createTask(TaskRequest request, User user) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority() != null ? request.getPriority() : Priority.MEDIUM);
        task.setStatus(Status.TODO);
        task.setCategory(request.getCategory() != null ? request.getCategory() : "Personal");
        task.setDueDate(request.getDueDate());
        task.setOwnerId(user.getId());
        return taskRepository.save(task);
    }

    public Task updateTask(String id, TaskRequest request, User user) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getOwnerId().equals(user.getId()))
            throw new RuntimeException("Unauthorized");

        if (request.getTitle() != null) task.setTitle(request.getTitle());
        if (request.getDescription() != null) task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        if (request.getPriority() != null) task.setPriority(request.getPriority());
        if (request.getDueDate() != null) task.setDueDate(request.getDueDate());
        if (request.getCategory() != null) task.setCategory(request.getCategory());

        return taskRepository.save(task);
    }

    public void deleteTask(String id, User user) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!task.getOwnerId().equals(user.getId()))
            throw new RuntimeException("Unauthorized");

        taskRepository.deleteById(id);
    }
}
