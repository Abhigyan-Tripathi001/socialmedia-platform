package com.cg.socialmedia.services.impl;

import com.cg.socialmedia.dto.PostDTO;
import com.cg.socialmedia.mapper.EntityMapper;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.services.PostService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository.findAll()
                .stream()
                .map(EntityMapper::toPostDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<PostDTO> getPostsByUserId(int userId) {
        return postRepository.findByUserUserId(userId)
                .stream()
                .map(EntityMapper::toPostDTO)
                .collect(Collectors.toList());
    }
}