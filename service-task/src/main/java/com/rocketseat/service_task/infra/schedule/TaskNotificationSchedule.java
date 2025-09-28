package com.rocketseat.service_task.infra.schedule;

import com.rocketseat.service_task.domain.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TaskNotificationSchedule {

    @Autowired
    private TaskService taskService;

    @Scheduled(fixedRate = 1000 * 10) // Uncomment this line to enable scheduling
    public void sendTaskNotifications() {
        taskService.sendNotificationsForDueTasks();
    }

}
