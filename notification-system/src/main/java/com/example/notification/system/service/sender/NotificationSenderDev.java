package com.example.notification.system.service.sender;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class NotificationSenderDev implements NotificationSender {

    @Value("${notification.sender.failure-rate}")
    private double failureRate;

    @Override
    public void send(Notification notification) {

        if (Math.random() < failureRate) {
            throw new RuntimeException("DEV simulated failure");
        }

        if (notification.getType() == NotificationType.EMAIL) {
            System.out.println("[DEV] EMAIL sent to " + notification.getRecipient());
        } else {
            System.out.println("[DEV] SMS sent to " + notification.getRecipient());
        }
    }
}
