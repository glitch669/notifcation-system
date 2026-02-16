package com.example.notification.system.service.sender;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("prod")
public class NotificationSenderProd implements NotificationSender {
    private static final Logger log =
            LoggerFactory.getLogger(NotificationSenderProd.class);

    @Value("${notification.sender.failure-rate}")
    private double failureRate;

    @Override
    public void send(Notification notification) {

        if (Math.random() < failureRate) {
            throw new RuntimeException("PROD simulated failure");
        }


        if (notification.getType() == NotificationType.EMAIL) {
            log.info("[PROD] EMAIL sent to " + notification.getRecipient());
        } else {
            log.info("[PROD] SMS sent to " + notification.getRecipient());
        }
    }
}
