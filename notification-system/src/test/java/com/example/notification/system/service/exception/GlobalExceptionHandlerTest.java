package com.example.notification.system.service.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler =
            new GlobalExceptionHandler();

    @Test
    void handle_invalid_notification() {

        InvalidNotificationException ex =
                new InvalidNotificationException("Invalid data");

        ResponseEntity<ApiErrorResponse> response =
                handler.handleInvalidNotification(ex);

        assertEquals(400, response.getBody().getStatus());
    }

    @Test
    void handle_not_found() {

        NotificationNotFoundException ex =
                new NotificationNotFoundException("Not found");

        ResponseEntity<ApiErrorResponse> response =
                handler.handleNotFound(ex);

        assertEquals(404, response.getBody().getStatus());
    }
}
