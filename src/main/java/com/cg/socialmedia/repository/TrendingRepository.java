package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.cg.socialmedia.dto.TrendingDTO;

import java.util.List;

@Repository
public interface TrendingRepository extends JpaRepository<Post, Integer> {

    @Query("""
            SELECT new com.cg.socialmedia.dto.TrendingDTO(
                p.postId,
                p.content,
                p.timestamp,
                u.userId,
                u.username,
                u.email,
                COUNT(DISTINCT l),
                COUNT(DISTINCT c)
            )
            FROM Post p
            JOIN p.user u
            LEFT JOIN p.likes l
            LEFT JOIN p.comments c
            GROUP BY p.postId, u.userId, u.username, u.email, p.content, p.timestamp
            ORDER BY (COUNT(DISTINCT l) + COUNT(DISTINCT c)) DESC
            """)
    Page<TrendingDTO> findTrendingPosts(Pageable pageable);
}
