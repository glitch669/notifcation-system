package com.example.notification.system.service.controller;

import com.example.notification.system.service.dto.NotificationApiResponse;
import com.example.notification.system.service.dto.NotificationRequest;
import com.example.notification.system.service.entity.Notification;
import com.example.notification.system.service.service.NotificationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<NotificationApiResponse> send(
            @Valid @RequestBody NotificationRequest request) {

        Notification notification = new Notification();
        notification.setType(request.getType());
        notification.setRecipient(request.getRecipient());
        notification.setMessage(request.getMessage());

        return ResponseEntity.ok(
                service.accept(notification)
        );
    }

    @PostMapping("/bulk")
    public ResponseEntity<List<NotificationApiResponse>> bulk(
            @RequestBody List<@Valid NotificationRequest> requests) {

        List<NotificationApiResponse> responses = new ArrayList<>();

        for (NotificationRequest request : requests) {

            Notification notification = new Notification();
            notification.setType(request.getType());
            notification.setRecipient(request.getRecipient());
            notification.setMessage(request.getMessage());

            responses.add(service.accept(notification));
        }

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotificationApiResponse> status(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                service.getStatus(id)
        );
    }
}
