package com.taskbuddy.api.repository;

import com.taskbuddy.api.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {
    List<Task> findByOwnerId(String ownerId);
    List<Task> findByOwnerIdAndStatus(String ownerId, String status);
}
