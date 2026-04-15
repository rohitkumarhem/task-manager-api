package com.example.taskmanager.service;

import com.example.taskmanager.domain.Task;
import com.example.taskmanager.dto.TaskRequest;

import java.util.List;

public interface TaskService {
    Task create(TaskRequest request);
    Task get(String id);
    Task update(String id, TaskRequest request);
    void delete(String id);
    List<Task> getAll(String status, int page, int size);
}