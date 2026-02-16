package com.example.notification.system.service.queue;

import com.example.notification.system.service.entity.Notification;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotificationQueueTest {

    @Test
    void enqueue_and_take() throws InterruptedException {

        NotificationQueue queue = new NotificationQueue();
        Notification notification = new Notification();

        queue.enqueue(notification);

        Notification taken = queue.take();

        assertNotNull(taken);
    }
}
