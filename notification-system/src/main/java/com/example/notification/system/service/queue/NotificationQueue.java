package com.example.notification.system.service.queue;

import com.example.notification.system.service.entity.Notification;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class NotificationQueue {

    private final BlockingQueue<Notification> queue =
            new LinkedBlockingQueue<>();

    public void enqueue(Notification notification) {
        queue.offer(notification);
    }

    public Notification take() throws InterruptedException {
        return queue.take();
    }
}

