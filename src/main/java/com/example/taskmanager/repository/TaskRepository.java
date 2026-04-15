package com.example.taskmanager.repository;

import com.example.taskmanager.domain.Task;
import java.util.*;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(String id);
    List<Task> findAll();
    void delete(String id);
}