package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.GroupDTO;
import com.cg.socialmedia.entity.Group;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.GroupNotFoundException;
import com.cg.socialmedia.repository.GroupRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.IGroupService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import jakarta.transaction.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class GroupServiceImplTest {

    @Autowired
    private IGroupService groupService;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setup() {
        groupRepository.deleteAll();
        userRepository.deleteAll();

        User admin = new User();
        admin.setUserID(1);
        admin.setUsername("Admin");

        userRepository.save(admin);

        Group g = new Group();
        g.setGroupID(1);
        g.setGroupName("Tech Group");
        g.setAdmin(admin);

        groupRepository.save(g);
    }

    @Test
    void testGetUserGroups() {
        List<GroupDTO> groups = groupService.getUserGroups(1);

        assertNotNull(groups);
        assertEquals(1, groups.size());
    }

    @Test
    void testGroupAdminMapping() {
        List<GroupDTO> groups = groupService.getUserGroups(1);

        assertEquals("Admin", groups.get(0).getAdminName());
    }

    @Test
    void testGroupNotFound() {
        assertThrows(GroupNotFoundException.class, () -> {
            groupService.getUserGroups(99);
        });
    }
}