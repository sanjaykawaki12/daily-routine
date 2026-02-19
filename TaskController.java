package com.tracker.routine_tracker.controller;

import com.tracker.routine_tracker.dto.TaskRequest;
import com.tracker.routine_tracker.entity.Task;
import com.tracker.routine_tracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/add")
    public String addTask(@RequestBody TaskRequest request) {
        return taskService.addTask(request);
    }

    @GetMapping("/user/{userId}")
    public List<Task> getTasks(@PathVariable Long userId) {
        return taskService.getTasksByUser(userId);
    }

    @PutMapping("/toggle/{taskId}")
    public String toggleTask(@PathVariable Long taskId) {
        return taskService.toggleTask(taskId);
    }
}
