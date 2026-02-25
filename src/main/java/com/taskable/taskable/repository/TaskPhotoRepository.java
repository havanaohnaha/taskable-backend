package com.taskable.taskable.repository;

import com.taskable.taskable.entity.TaskPhoto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskPhotoRepository extends JpaRepository<TaskPhoto, Long> {
    List<TaskPhoto> findByTaskId(Long taskId);
}
