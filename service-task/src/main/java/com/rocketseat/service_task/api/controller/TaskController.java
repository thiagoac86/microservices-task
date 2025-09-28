package com.rocketseat.service_task.api.controller;

import com.rocketseat.service_task.api.assembler.TaskRequestDisassembler;
import com.rocketseat.service_task.api.model.input.TaskRequest;
import com.rocketseat.service_task.domain.model.Task;
import com.rocketseat.service_task.domain.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskRequestDisassembler disassembler;

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody TaskRequest request) {
        Task newTask = disassembler.toDomainObject(request);
        taskRepository.save(newTask);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTask);
    }

}
