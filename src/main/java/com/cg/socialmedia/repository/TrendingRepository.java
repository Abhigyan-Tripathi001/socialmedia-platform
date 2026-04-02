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

    @Query("SELECT new com.cg.socialmedia.dto.TrendingDTO(" +
           "p.postID, p.content, p.timestamp, u.userID, u.username, u.email, " +
           "COUNT(DISTINCT l), COUNT(DISTINCT c)) " +
           "FROM Post p " +
           "JOIN p.user u " +
           "LEFT JOIN p.likes l " +
           "LEFT JOIN p.comments c " +
           "WHERE LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "GROUP BY p.postID, u.userID, u.username, u.email, p.content, p.timestamp")
    Page<TrendingDTO> findTrendingByKeyword(@org.springframework.data.repository.query.Param("keyword") String keyword, org.springframework.data.domain.Pageable pageable);

    @Query("SELECT COUNT(p) FROM Post p WHERE LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    long countByKeyword(@org.springframework.data.repository.query.Param("keyword") String keyword);
}
