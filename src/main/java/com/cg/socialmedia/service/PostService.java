package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.PostDTO;
import java.util.List;

public interface PostService {
    List<PostDTO> getAllPosts();
    List<PostDTO> getPostsByUserId(int userId);
}