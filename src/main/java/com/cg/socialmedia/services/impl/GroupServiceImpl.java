package com.cg.socialmedia.services.impl;

import com.cg.socialmedia.dto.GroupDTO;
import com.cg.socialmedia.entity.GroupEntity;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.GroupRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.services.GroupService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupServiceImpl implements GroupService {

    private final GroupRepository repo;
    private final UserRepository userRepo;

    public GroupServiceImpl(GroupRepository repo,UserRepository userRepo){
        this.repo = repo;
        this.userRepo = userRepo;
    }


    @Override
    public List<GroupDTO> getGroupsByUser(int userId) {

        if (!userRepo.existsById(userId)) {
            throw new RuntimeException("User not found!");
        }

        List<GroupEntity> groups = repo.findByAdminId(userId);

        return groups.stream()
                .map(EntityMapper::toGroupDTO)
                .toList();
    }
}
