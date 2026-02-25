package com.taskable.taskable.controller;

import com.taskable.taskable.entity.Bid;
import com.taskable.taskable.entity.Task;
import com.taskable.taskable.service.TaskService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
@CrossOrigin
public class TaskDetailController {

    private final TaskService taskService;

    public TaskDetailController(TaskService taskService) {
        this.taskService = taskService;
    }

    // ✅ Task details
    @GetMapping("/{taskId}")
    public Task getTask(@PathVariable Long taskId) {
        return taskService.getTaskById(taskId);
    }

    // ✅ All bids for task
    @GetMapping("/{taskId}/bids")
    public List<Bid> getBids(@PathVariable Long taskId) {
        return taskService.getBidsForTask(taskId);
    }

    // ✅ Tasker selects helper
    @PostMapping("/{taskId}/select/{bidId}")
    public void selectHelper(
            @PathVariable Long taskId,
            @PathVariable Long bidId
    ) {
        taskService.selectHelper(taskId, bidId);
    }
}
