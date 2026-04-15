package com.example.taskmanager.service;

import com.example.taskmanager.domain.Task;
import com.example.taskmanager.dto.TaskRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class TaskServiceTest {

    @Autowired
    TaskService service;

    @Test
    void createTask() {
        TaskRequest req = new TaskRequest();
        req.title = "Test";
        req.due_date = LocalDate.now().plusDays(1);

        Task task = service.create(req);

        assertNotNull(task.getId());
    }
}
