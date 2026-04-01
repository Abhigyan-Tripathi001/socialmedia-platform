package com.cg.socialmedia.service;

import com.cg.socialmedia.dto.PostDTO;
import java.util.List;

public interface IPostService {

    //  /users/{userId}/posts
    List<PostDTO> getUserPosts(Integer userId);

    //  /users/{userId}/posts/{postId}
    PostDTO getUserPostById(Integer userId, Integer postId);

    //  /feed
    List<PostDTO> getFeed();

    //  /trending
    List<PostDTO> getTrendingPosts();
}