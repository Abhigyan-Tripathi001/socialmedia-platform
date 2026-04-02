package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.GroupDTO;
import com.cg.socialmedia.service.IGroupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class GroupController {

    private final IGroupService service;

    public GroupController(IGroupService service) {
        this.service = service;
    }

    //  /users/{userId}/groups
    @GetMapping("/users/{userId}/groups")
    public ResponseEntity<List<GroupDTO>> getGroups(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(
                service.getUserGroups(userId)
        );
    }
}