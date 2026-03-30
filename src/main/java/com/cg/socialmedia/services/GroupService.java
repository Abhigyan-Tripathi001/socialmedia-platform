package com.cg.socialmedia.services;

import com.cg.socialmedia.dto.GroupDTO;

import java.util.List;

public interface GroupService {

    List<GroupDTO> getGroupsByUser(int userId);
}