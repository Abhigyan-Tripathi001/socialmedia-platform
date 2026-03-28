package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Comment;
import com.cg.socialmedia.entity.Like;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LikeRepository extends JpaRepository<Like, Integer> {
}
