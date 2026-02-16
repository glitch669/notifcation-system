package com.example.notification.system.service.Scheduler;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationStatus;
import com.example.notification.system.service.queue.NotificationQueue;
import com.example.notification.system.service.repository.NotificationRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RetryScheduler {

    private final NotificationRepository repository;
    private final NotificationQueue queue;

    public RetryScheduler(NotificationRepository repository,
                          NotificationQueue queue) {
        this.repository = repository;
        this.queue = queue;
    }

    @Scheduled(fixedDelayString = "${notification.retry.delay}")
    public void retryFailedNotifications() {

        List<Notification> retryList =
                repository.findByStatus(NotificationStatus.RETRY);

        for (Notification notification : retryList) {
            queue.enqueue(notification);
        }
    }
}
