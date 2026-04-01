package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.CommentDTO;
import java.util.List;

public interface ICommentService {

    //  /users/{userId}/posts/{postId}
    List<CommentDTO> getCommentsOfPost(Integer userId, Integer postId);
}