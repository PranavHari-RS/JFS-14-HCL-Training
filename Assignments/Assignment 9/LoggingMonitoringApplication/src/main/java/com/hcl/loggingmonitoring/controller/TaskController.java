package com.hcl.loggingmonitoring.controller;

import com.hcl.loggingmonitoring.dto.TaskRequest;
import com.hcl.loggingmonitoring.dto.TaskResponse;
import com.hcl.loggingmonitoring.service.TaskService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskController.class);

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskRequest request) {

        logger.info("Received request to create task");

        TaskResponse response = taskService.createTask(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponse>> getAllTasks() {

        logger.info("Received request to fetch all tasks");

        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
            @PathVariable Long id) {

        logger.info("Received request to fetch task. taskId={}", id);

        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id) {

        logger.info("Received request to delete task. taskId={}", id);

        taskService.deleteTask(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/simulate-failure")
    public ResponseEntity<Void> simulateFailure() {

        taskService.simulateServiceFailure();

        return ResponseEntity.ok().build();
    }
}