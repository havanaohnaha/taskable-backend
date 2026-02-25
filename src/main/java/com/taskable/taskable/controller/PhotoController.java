package com.taskable.taskable.controller;

import java.io.IOException;
import com.taskable.taskable.entity.TaskPhoto;
import com.taskable.taskable.entity.User;
import com.taskable.taskable.entity.Task;
import com.taskable.taskable.repository.TaskPhotoRepository;
import com.taskable.taskable.repository.TaskRepository;
import com.taskable.taskable.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@CrossOrigin
@RequestMapping("/helper/tasks")
public class PhotoController {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskPhotoRepository taskPhotoRepository;

    public PhotoController(TaskRepository taskRepository,
                           UserRepository userRepository,
                           TaskPhotoRepository taskPhotoRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.taskPhotoRepository = taskPhotoRepository;
    }

    @PostMapping("/{taskId}/before-photo")
    public String uploadBeforePhoto(
            @PathVariable Long taskId,
            @RequestParam Long helperId,
            @RequestParam MultipartFile file) {

        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        User helper = userRepository.findById(helperId)
                .orElseThrow(() -> new RuntimeException("Helper not found"));

        // save file locally (simple version)
        try {
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get("uploads/" + fileName);

            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());

            TaskPhoto photo = new TaskPhoto();
            photo.setTask(task);
            photo.setHelper(helper);
            photo.setUploadedBy(helper);
            photo.setType("BEFORE");
            photo.setImageUrl(path.toString());

            taskPhotoRepository.save(photo);

            return "Before photo uploaded";

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload photo", e);
        }
    }
    @PostMapping("/{taskId}/after")
    public String uploadAfterPhoto(
            @PathVariable Long taskId,
            @RequestParam Long helperId,
            @RequestParam MultipartFile file
    ) {
        try {
            Task task = taskRepository.findById(taskId)
                    .orElseThrow(() -> new RuntimeException("Task not found"));

            User helper = userRepository.findById(helperId)
                    .orElseThrow(() -> new RuntimeException("Helper not found"));

            // save file locally
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path path = Paths.get("uploads/" + fileName);
            Files.createDirectories(path.getParent());
            Files.write(path, file.getBytes());

            TaskPhoto photo = new TaskPhoto();
            photo.setTask(task);
            photo.setHelper(helper);
            photo.setUploadedBy(helper);
            photo.setType("AFTER");
            photo.setImageUrl(path.toString());

            taskPhotoRepository.save(photo);

            // MARK TASK COMPLETED
            task.setStatus("COMPLETED");
            taskRepository.save(task);

            return "After photo uploaded & task completed";

        } catch (IOException e) {
            throw new RuntimeException("Failed to upload after photo", e);
        }
    }
}