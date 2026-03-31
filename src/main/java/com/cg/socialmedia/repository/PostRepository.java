package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Post;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PostRepository extends JpaRepository<Post, Integer> {
	
	List<Post> findByUserUserId(int userId);
    List<Post> findByUserUserIdInOrderByTimestampDesc(List<Integer> userIds);
}