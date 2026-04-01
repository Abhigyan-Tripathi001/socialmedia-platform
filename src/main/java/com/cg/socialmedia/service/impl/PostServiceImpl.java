package com.cg.socialmedia.service.impl;

import com.cg.socialmedia.dto.PostDTO;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.exception.PostNotFoundException;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.service.IPostService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements IPostService {

    private final PostRepository postRepository;

    public PostServiceImpl(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // /users/{userId}/posts
    @Override
    public List<PostDTO> getUserPosts(Integer userId) {
    	List<Post> posts = postRepository.findByUser_UserID(userId);

    	if (posts.isEmpty()) {
    	    throw new PostNotFoundException(
    	            "No posts found for user id: " + userId);
    	}

    	return posts.stream()
    	        .map(EntityMapper::toPostDTO)
    	        .toList();
//        return postRepository.findByUser_UserID(userId)
//                .stream()
//                .map(EntityMapper::toPostDTO)
//                .toList();
    }

    // /users/{userId}/posts/{postId}
    @Override
    public PostDTO getUserPostById(Integer userId, Integer postId) {
        Post post = postRepository
                .findByPostIDAndUser_UserID(postId, userId);

        if (post == null) {
            throw new PostNotFoundException(
                    "Post not found with id: " + postId + " for user: " + userId);
        }

        return EntityMapper.toPostDTO(post);
    }

    
}