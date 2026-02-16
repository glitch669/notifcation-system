package com.example.notification.system.service.sender;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationType;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class NotificationSenderDevTest {

    @Test
    void send_email_success_when_failure_rate_zero() throws Exception {

        NotificationSenderDev sender = new NotificationSenderDev();

        // Inject private field using reflection
        Field field = NotificationSenderDev.class.getDeclaredField("failureRate");
        field.setAccessible(true);
        field.set(sender, 0.0);

        Notification notification = new Notification();
        notification.setType(NotificationType.EMAIL);
        notification.setRecipient("test@test.com");

        assertDoesNotThrow(() -> sender.send(notification));
    }

    @Test
    void send_should_throw_when_failure_rate_one() throws Exception {

        NotificationSenderDev sender = new NotificationSenderDev();

        Field field = NotificationSenderDev.class.getDeclaredField("failureRate");
        field.setAccessible(true);
        field.set(sender, 1.0);

        Notification notification = new Notification();
        notification.setType(NotificationType.EMAIL);
        notification.setRecipient("test@test.com");

        assertThrows(RuntimeException.class,
                () -> sender.send(notification));
    }
}
