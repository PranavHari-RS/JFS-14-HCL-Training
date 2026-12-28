package com.hcl.loggingmonitoring.service;

import com.hcl.loggingmonitoring.dto.TaskRequest;
import com.hcl.loggingmonitoring.dto.TaskResponse;
import com.hcl.loggingmonitoring.exception.TaskNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private static final Logger logger =
            LoggerFactory.getLogger(TaskService.class);

    private final ConcurrentHashMap<Long, TaskResponse> tasks =
            new ConcurrentHashMap<>();

    private final AtomicLong idGenerator = new AtomicLong(0);

    public TaskResponse createTask(TaskRequest request) {

        Long id = idGenerator.incrementAndGet();

        TaskResponse task = new TaskResponse(
                id,
                request.title(),
                request.description(),
                "PENDING"
        );

        tasks.put(id, task);

        logger.info("Task created successfully. taskId={}", id);

        return task;
    }

    public List<TaskResponse> getAllTasks() {

        logger.debug("Fetching all tasks");

        return List.copyOf(tasks.values());
    }

    public TaskResponse getTaskById(Long id) {

        logger.debug("Fetching task. taskId={}", id);

        TaskResponse task = tasks.get(id);

        if (task == null) {

            logger.warn("Task not found. taskId={}", id);

            throw new TaskNotFoundException(
                    "Task not found with ID: " + id
            );
        }

        return task;
    }

    public void deleteTask(Long id) {

        if (!tasks.containsKey(id)) {

            logger.warn("Cannot delete missing task. taskId={}", id);

            throw new TaskNotFoundException(
                    "Task not found with ID: " + id
            );
        }

        tasks.remove(id);

        logger.info("Task deleted successfully. taskId={}", id);
    }

    public void simulateServiceFailure() {

        logger.info("Simulating a service failure for demonstration");

        throw new IllegalStateException(
                "Simulated internal service failure"
        );
    }
}