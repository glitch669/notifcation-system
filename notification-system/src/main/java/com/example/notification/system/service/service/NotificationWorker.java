package com.example.notification.system.service.service;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationStatus;
import com.example.notification.system.service.queue.NotificationQueue;
import com.example.notification.system.service.repository.NotificationRepository;
import com.example.notification.system.service.sender.NotificationSender;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;

@Component
public class NotificationWorker {

    private final NotificationQueue queue;
    private final NotificationRepository repository;
    private final ExecutorService executorService;
    private final NotificationSender sender;

    @Value("${notification.retry.max}")
    private int maxRetries;

    public NotificationWorker(NotificationQueue queue,
                              NotificationRepository repository,
                              ExecutorService executorService,
                              NotificationSender sender) {
        this.queue = queue;
        this.repository = repository;
        this.executorService = executorService;
        this.sender = sender;
    }

    @Value("${notification.worker.count}")
    private int workerCount;
    @PostConstruct
    @Async
    public void startWorkers() {

        for (int i = 0; i < workerCount; i++) {
            executorService.submit(this::process);
        }
    }


    private void process() {

        while (true) {
            try {
                Notification notification = queue.take();

                try {
                    sender.send(notification);
                    notification.setStatus(NotificationStatus.SENT);
                } catch (Exception e) {
                    e.printStackTrace();
                    notification.setRetryCount(notification.getRetryCount() + 1);
                    if (notification.getRetryCount() >= maxRetries) {
                        notification.setStatus(NotificationStatus.FAILED);
                    } else {
                        notification.setStatus(NotificationStatus.RETRY);
                    }
                }

                repository.save(notification);

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
