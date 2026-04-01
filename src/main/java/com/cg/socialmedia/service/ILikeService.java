package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.LikeDTO;
import java.util.List;

public interface ILikeService {

    // /users/{userId}/posts/{postId}/likes
    List<LikeDTO> getLikesOfPost(Integer userId, Integer postId);
}