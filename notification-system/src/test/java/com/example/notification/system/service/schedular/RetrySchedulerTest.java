package com.example.notification.system.service.Scheduler;

import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationStatus;
import com.example.notification.system.service.queue.NotificationQueue;
import com.example.notification.system.service.repository.NotificationRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.mockito.Mockito.*;

class RetrySchedulerTest {

    @Test
    void retry_failed_notifications() {

        NotificationRepository repository = mock(NotificationRepository.class);
        NotificationQueue queue = mock(NotificationQueue.class);

        Notification notification = new Notification();
        notification.setStatus(NotificationStatus.RETRY);

        when(repository.findByStatus(NotificationStatus.RETRY))
                .thenReturn(List.of(notification));

        RetryScheduler scheduler = new RetryScheduler(repository, queue);

        scheduler.retryFailedNotifications();

        verify(queue).enqueue(notification);
    }
}
