package com.rocketseat.service_task.api.model.input;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class TaskRequest {
    private String title;
    private String description;
    private String email;
    private LocalDateTime dueDate;
    private boolean notified;
}
