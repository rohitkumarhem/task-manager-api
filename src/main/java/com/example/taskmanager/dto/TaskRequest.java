package com.example.taskmanager.dto;

import java.time.LocalDate;

public class TaskRequest {
    public String title;
    public String description;
    public String status;
    public LocalDate due_date;
}