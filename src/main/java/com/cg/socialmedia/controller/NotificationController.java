package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.service.INotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class NotificationController {

    private final INotificationService service;

    public NotificationController(INotificationService service) {
        this.service = service;
    }

    //  /users/{userId}/notifications
    @GetMapping("/users/{userId}/notifications")
    public ResponseEntity<List<NotificationDTO>> getNotifications(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                service.getUserNotifications(userId)
        );
    }
}