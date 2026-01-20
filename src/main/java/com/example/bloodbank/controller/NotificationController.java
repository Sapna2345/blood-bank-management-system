package com.example.bloodbank.controller;

import com.example.bloodbank.model.RequestNotification;
import com.example.bloodbank.repository.RequestNotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private RequestNotificationRepository notificationRepository;

    @PostMapping
    public ResponseEntity<RequestNotification> createNotification(@RequestBody RequestNotification req) {
        RequestNotification saved = notificationRepository.save(req);
        return ResponseEntity.ok(saved);
    }
}