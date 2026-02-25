package com.taskable.taskable.repository;

import com.taskable.taskable.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTaskerId(Long taskerId);

    List<Task> findByTaskerIdAndStatus(Long taskerId, String status);
    List<Task> findByStatus(String status);
    List<Task> findByAssignedHelperId(Long helperId);
}
