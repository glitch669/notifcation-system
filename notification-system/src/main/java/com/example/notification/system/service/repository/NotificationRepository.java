package com.example.notification.system.service.repository;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByStatus(NotificationStatus status);
}
