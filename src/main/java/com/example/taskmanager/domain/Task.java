package com.example.taskmanager.domain;

import java.time.LocalDate;

public class Task {

    private String id;
    private String title;
    private String description;
    private TaskStatus status;
    private LocalDate dueDate;

    private Task() {}

    public static class Builder {
        private final Task task = new Task();

        public Builder id(String id) { task.id = id; return this; }
        public Builder title(String title) { task.title = title; return this; }
        public Builder description(String desc) { task.description = desc; return this; }
        public Builder status(TaskStatus status) { task.status = status; return this; }
        public Builder dueDate(LocalDate date) { task.dueDate = date; return this; }

        public Task build() {
            if (task.status == null) task.status = TaskStatus.PENDING;
            return task;
        }
    }

    // getters & setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public TaskStatus getStatus() { return status; }
    public void setStatus(TaskStatus status) { this.status = status; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}