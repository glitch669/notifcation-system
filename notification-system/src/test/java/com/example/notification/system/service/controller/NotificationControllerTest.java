package com.example.notification.system.service.controller;

import com.example.notification.system.service.dto.NotificationApiResponse;
import com.example.notification.system.service.dto.NotificationRequest;
import com.example.notification.system.service.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(NotificationController.class)
class NotificationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private NotificationService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void send_single_notification() throws Exception {

        NotificationRequest request =
                new NotificationRequest(null, null, null);

        request.setType(null);
        request.setRecipient("test@test.com");
        request.setMessage("hello");

        NotificationApiResponse response =
                new NotificationApiResponse(1L, "ACCEPTED", "Notification request accepted");

        Mockito.when(service.accept(Mockito.any()))
                .thenReturn(response);

        mockMvc.perform(post("/notifications")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ACCEPTED"));
    }

    @Test
    void send_bulk_notifications() throws Exception {

        NotificationRequest request =
                new NotificationRequest(null, "test@test.com", "hello");

        NotificationApiResponse response =
                new NotificationApiResponse(1L, "ACCEPTED", "Notification request accepted");

        Mockito.when(service.accept(Mockito.any()))
                .thenReturn(response);

        mockMvc.perform(post("/notifications/bulk")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(List.of(request))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].status").value("ACCEPTED"));
    }

    @Test
    void get_status() throws Exception {

        NotificationApiResponse response =
                new NotificationApiResponse(1L, "SENT", "Notification status retrieved");

        Mockito.when(service.getStatus(1L)).thenReturn(response);

        mockMvc.perform(get("/notifications/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SENT"));
    }
}
