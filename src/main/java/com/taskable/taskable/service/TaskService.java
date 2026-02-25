package com.taskable.taskable.service;
import jakarta.transaction.Transactional;
import com.taskable.taskable.entity.User;
import com.taskable.taskable.entity.Bid;
import com.taskable.taskable.entity.Task;
import com.taskable.taskable.repository.BidRepository;
import com.taskable.taskable.repository.TaskRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final BidRepository bidRepository;

    public TaskService(TaskRepository taskRepository, BidRepository bidRepository) {
        this.taskRepository = taskRepository;
        this.bidRepository = bidRepository;
    }

    // Create task
    public Task createTask(Task task, User tasker) {
        task.setTasker(tasker);      // assign tasker
        task.setStatus("OPEN");      // default status
        return taskRepository.save(task);
    }

    // Tasker dashboard - my tasks
    public List<Task> getTasksByTasker(Long taskerId) {
        return taskRepository.findByTaskerId(taskerId);
    }

    // Task detail
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId).orElseThrow();
    }

    // Get all bids for a task
    public List<Bid> getBidsForTask(Long taskId) {
        return bidRepository.findByTaskId(taskId);
    }

    // Select helper (Tasker action)

    @Transactional
    public Task selectHelper(Long taskId, Long bidId) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        Bid bid = bidRepository.findById(bidId)
                .orElseThrow(() -> new RuntimeException("Bid not found"));

        task.setAssignedHelper(bid.getHelper());
        task.setStatus("ASSIGNED");

        bid.setStatus("SELECTED");

        taskRepository.save(task);
        bidRepository.save(bid);

        return task;
    }
    public List<Task> getAllTasksForTasker(Long taskerId) {
        return taskRepository.findByTaskerId(taskerId);
    }

    public List<Task> getTasksByStatus(Long taskerId, String status) {
        return taskRepository.findByTaskerIdAndStatus(taskerId, status);
    }
    public List<Task> getOpenTasks() {
        return taskRepository.findByStatus("OPEN");
    }
    public Task acceptTask(Long taskId, User helper) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (!"OPEN".equals(task.getStatus())) {
            throw new RuntimeException("Task already assigned");
        }

        task.setAssignedHelper(helper);
        task.setStatus("ASSIGNED");

        return taskRepository.save(task);
    }



}
