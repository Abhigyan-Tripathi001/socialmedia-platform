package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.NotificationDTO;
import com.cg.socialmedia.services.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }


    @GetMapping("/{userId}/notifications")
    public ResponseEntity<List<NotificationDTO>> getNotifications(@PathVariable int userId) {
        List<NotificationDTO> notifications = service.getNotifications(userId);
        return ResponseEntity.ok(notifications);
    }
}
