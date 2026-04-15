package com.example.taskmanager.service;

import com.example.taskmanager.domain.*;
import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository repo;

    public TaskServiceImpl(TaskRepository repo) {
        this.repo = repo;
    }

    public Task create(TaskRequest req) {

        if (req.title == null || req.due_date == null)
            throw new IllegalArgumentException("Title & due_date required");

        if (req.due_date.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Due date must be future");

        Task task = new Task.Builder()
                .id(UUID.randomUUID().toString())
                .title(req.title)
                .description(req.description)
                .status(req.status == null ? TaskStatus.PENDING : TaskStatus.valueOf(req.status))
                .dueDate(req.due_date)
                .build();

        return repo.save(task);
    }

    public Task get(String id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task update(String id, TaskRequest req) {
        Task task = get(id);

        if (req.title != null) task.setTitle(req.title);
        if (req.description != null) task.setDescription(req.description);
        if (req.status != null) task.setStatus(TaskStatus.valueOf(req.status));
        if (req.due_date != null) task.setDueDate(req.due_date);

        return repo.save(task);
    }

    public void delete(String id) {
        get(id);
        repo.delete(id);
    }

    public List<Task> getAll(String status, int page, int size) {

        List<Task> tasks = repo.findAll();

        if (status != null)
            tasks = tasks.stream()
                    .filter(t -> t.getStatus().name().equals(status))
                    .toList();

        return tasks.stream()
                .sorted(Comparator.comparing(Task::getDueDate))
                .skip((long) page * size)
                .limit(size)
                .collect(Collectors.toList());
    }
}