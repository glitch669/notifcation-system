package com.example.notification.system.service.sender;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationType;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

class NotificationSenderProdTest {

    @Test
    void send_success_when_failure_rate_zero() throws Exception {

        NotificationSenderProd sender = new NotificationSenderProd();

        Field field = NotificationSenderProd.class.getDeclaredField("failureRate");
        field.setAccessible(true);
        field.set(sender, 0.0);

        Notification notification = new Notification();
        notification.setType(NotificationType.SMS);
        notification.setRecipient("9999999999");

        assertDoesNotThrow(() -> sender.send(notification));
    }
}
