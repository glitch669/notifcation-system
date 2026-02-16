package com.example.notification.system.service.service;

import com.example.notification.system.service.dto.NotificationApiResponse;
import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.entity.NotificationStatus;
import com.example.notification.system.service.repository.NotificationRepository;
import com.example.notification.system.service.queue.NotificationQueue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class NotificationServiceTest {

    @Mock
    private NotificationRepository repository;

    @Mock
    private NotificationQueue queue;

    @InjectMocks
    private NotificationService service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void accept_valid_notification() {

        Notification notification = new Notification();
        notification.setRecipient("test@test.com");
        notification.setMessage("hello");

        when(repository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        NotificationApiResponse response = service.accept(notification);

        assertEquals("ACCEPTED", response.getStatus());
        verify(queue).enqueue(any());
    }

    @Test
    void reject_empty_recipient() {

        Notification notification = new Notification();
        notification.setRecipient("");
        notification.setMessage("hello");

        NotificationApiResponse response = service.accept(notification);

        assertEquals("REJECTED", response.getStatus());
        verify(repository, never()).save(any());
    }

    @Test
    void get_status_success() {

        Notification notification = new Notification();
        notification.setId(1L);
        notification.setStatus(NotificationStatus.SENT);

        when(repository.findById(1L)).thenReturn(Optional.of(notification));

        NotificationApiResponse response = service.getStatus(1L);

        assertEquals("SENT", response.getStatus());
    }
}
