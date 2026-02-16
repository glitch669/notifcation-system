package com.example.notification.system.service.service;

import com.example.notification.system.service.dto.NotificationApiResponse;
import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationStatus;
import com.example.notification.system.service.exception.NotificationNotFoundException;
import com.example.notification.system.service.queue.NotificationQueue;
import com.example.notification.system.service.repository.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository repository;
    private final NotificationQueue queue;

    public NotificationService(NotificationRepository repository,
                               NotificationQueue queue) {
        this.repository = repository;
        this.queue = queue;
    }

    public NotificationApiResponse accept(Notification notification) {
        if (notification.getRecipient() == null ||
                notification.getRecipient().isBlank()) {

            return new NotificationApiResponse(
                    null,
                    "REJECTED",
                    "Recipient must not be empty"
            );
        }

        if (notification.getMessage() == null ||
                notification.getMessage().isBlank()) {

            return new NotificationApiResponse(
                    null,
                    "REJECTED",
                    "Message must not be empty"
            );
        }


        notification.setStatus(NotificationStatus.PENDING);
        Notification saved = repository.save(notification);

        queue.enqueue(saved);

        return new NotificationApiResponse(
                saved.getId(),
                "ACCEPTED",
                "Notification request accepted"
        );
    }


    public NotificationApiResponse getStatus(Long id) {

        Notification notification = repository.findById(id)
                .orElseThrow(() ->
                        new NotificationNotFoundException(
                                "Notification not found with id: " + id));

        return new NotificationApiResponse(
                notification.getId(),
                notification.getStatus().name(),
                "Notification status retrieved"
        );
    }

}
