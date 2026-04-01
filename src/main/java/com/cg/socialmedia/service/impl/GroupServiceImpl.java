package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.GroupDTO;
import com.cg.socialmedia.entity.Group;
import com.cg.socialmedia.exception.GroupNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.GroupRepository;
import com.cg.socialmedia.service.IGroupService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements IGroupService {

    private final GroupRepository groupRepository;

    public GroupServiceImpl(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    //  /users/{userId}/groups
    @Override
    public List<GroupDTO> getUserGroups(Integer userId) {

        List<Group> groups = groupRepository.findByAdmin_UserID(userId);

        if (groups.isEmpty()) {
            throw new GroupNotFoundException(
                    "No groups found for user id: " + userId);
        }

        return groups.stream()
                .map(EntityMapper::toGroupDTO)
                .toList();
    }
}