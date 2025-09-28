package com.rocketseat.service_task.domain.service;

import com.rocketseat.service_task.domain.model.Task;
import com.rocketseat.service_task.infra.client.NotificationClient;
import com.rocketseat.service_task.domain.repository.TaskRepository;
import com.rocketseat.service_task.infra.dto.NotificationRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private NotificationClient notificationClient;

    public void sendNotificationsForDueTasks(){
        LocalDateTime deadline = LocalDateTime.now().plusDays(1);
        List<Task> tasks = taskRepository.findByNotifiedFalseAndDueDateBefore(deadline);
        for (Task task : tasks) {
            NotificationRequest request = new NotificationRequest(
                    "Sua tarefa: " + task.getTitle() + " está próxima do prazo!",
                    task.getEmail()
            );
            notificationClient.sendNotification(request);
            task.setNotified(true);
            taskRepository.save(task);
        }
    }

}
