package com.taskable.taskable.controller;

import com.taskable.taskable.entity.Task;
import com.taskable.taskable.repository.TaskRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/helper/tasks")
@CrossOrigin
public class HelperTaskController {

    private final TaskRepository taskRepository;

    public HelperTaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // ✅ GET tasks assigned to helper
    @GetMapping("/assigned/{helperId}")
    public List<Task> getAssignedTasks(@PathVariable Long helperId) {
        return taskRepository.findByAssignedHelperId(helperId);
    }
}