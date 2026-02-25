package com.taskable.taskable.controller;
import java .util.List;
import com.taskable.taskable.entity.Task;
import com.taskable.taskable.entity.User;
import com.taskable.taskable.entity.Bid;
import com.taskable.taskable.service.TaskService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tasker")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create-task")
    public Task createTask(@RequestBody Task task) {

        User tasker = new User();
        tasker.setId(1L); // dummy tasker for hackathon

        return taskService.createTask(task, tasker);
    }
    @GetMapping("/my-tasks/{taskerId}")
    public List<Task> getMyTasks(@PathVariable Long taskerId) {
        return taskService.getTasksByTasker(taskerId);
    }
    @GetMapping("/task/{taskId}")
    public Task getTaskById(@PathVariable Long taskId) {
        return taskService.getTaskById(taskId);
    }

    @GetMapping("/task/{taskId}/bids")
    public List<Bid> getBids(@PathVariable Long taskId) {
        return taskService.getBidsForTask(taskId);
    }

    @PostMapping("/task/{taskId}/select/{bidId}")
    public Task selectHelper(
            @PathVariable Long taskId,
            @PathVariable Long bidId
    ) {
        return taskService.selectHelper(taskId, bidId);
    }
    @GetMapping("/dashboard/{taskerId}")
    public List<Task> getDashboardTasks(@PathVariable Long taskerId) {
        return taskService.getAllTasksForTasker(taskerId);
    }

    @GetMapping("/dashboard/{taskerId}/{status}")
    public List<Task> getDashboardTasksByStatus(
            @PathVariable Long taskerId,
            @PathVariable String status) {

        return taskService.getTasksByStatus(taskerId, status.toUpperCase());
    }

}
