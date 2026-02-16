package com.example.notification.system.service.sender;

import com.example.notification.system.service.entity.Notification;

public interface NotificationSender {
    void send(Notification notification);
}
