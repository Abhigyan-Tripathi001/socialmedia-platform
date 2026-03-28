package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.MessageDTO;
import com.cg.socialmedia.services.MessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final MessageService service;

    public MessageController(MessageService service) {
        this.service = service;
    }

    @GetMapping("/sender/{senderId}")
    public ResponseEntity<List<MessageDTO>> getMessages(@PathVariable int senderId) {
        return ResponseEntity.ok(service.getMessagesBySender(senderId));
    }
}

