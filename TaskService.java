package com.tracker.routine_tracker.service;

import com.tracker.routine_tracker.dto.TaskRequest;
import com.tracker.routine_tracker.entity.Task;
import com.tracker.routine_tracker.entity.User;
import com.tracker.routine_tracker.repository.TaskRepository;
import com.tracker.routine_tracker.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    public String addTask(TaskRequest request) {

        User user = userRepository.findById(request.getUserId()).orElse(null);

        if (user == null) {
            return "User not found!";
        }

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setCompleted(false);
        task.setDate(LocalDate.now());
        task.setUser(user);

        taskRepository.save(task);

        return "Task added successfully!";
    }

    public List<Task> getTasksByUser(Long userId) {
        return taskRepository.findByUserId(userId);
    }

    public String toggleTask(Long taskId) {
        Task task = taskRepository.findById(taskId).orElse(null);

        if (task == null) {
            return "Task not found!";
        }

        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);

        return "Task updated!";
    }
}
