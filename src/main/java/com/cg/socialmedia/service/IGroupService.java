package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.GroupDTO;
import java.util.List;

public interface IGroupService {

    // /users/{userId}/groups
    List<GroupDTO> getUserGroups(Integer userId);
}