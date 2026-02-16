package com.example.notification.system.service.dto;



public class NotificationApiResponse {

    private Long id;
    private String status;
    private String message;

    public NotificationApiResponse(Long id, String status, String message) {
        this.id = id;
        this.status = status;
        this.message = message;
    }

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}


