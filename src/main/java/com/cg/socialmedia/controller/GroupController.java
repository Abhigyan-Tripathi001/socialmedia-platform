package com.cg.socialmedia.controller;

import com.cg.socialmedia.dto.GroupDTO;
import com.cg.socialmedia.services.GroupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/users")
public class GroupController {

    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @GetMapping("/{userId}/groups")
    public ResponseEntity<?> getGroupsByUser(@PathVariable int userId) {

        List<GroupDTO> groups = groupService.getGroupsByUser(userId);

        if (groups.isEmpty()) {
            return ResponseEntity.ok("No groups for this user");
        }

        return ResponseEntity.ok(groups);
    }
}