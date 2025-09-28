package com.rocketseat.service_task.domain.repository;

import com.rocketseat.service_task.domain.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByNotifiedFalseAndDueDateBefore(LocalDateTime dateTime);

}
