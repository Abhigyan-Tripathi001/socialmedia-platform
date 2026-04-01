package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.service.IMessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MessageController {

    private final IMessageService service;

    public MessageController(IMessageService service) {
        this.service = service;
    }

    //  /users/{userId}/messages
    @GetMapping("/users/{userId}/messages")
    public ResponseEntity<List<MessageDTO>> getMessages(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                service.getUserMessages(userId)
        );
    }
}