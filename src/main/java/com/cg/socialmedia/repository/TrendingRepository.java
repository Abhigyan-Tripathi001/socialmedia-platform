package com.cg.socialmedia.repository;

import com.cg.socialmedia.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.cg.socialmedia.dto.TrendingDTO;


@Repository
public interface TrendingRepository extends JpaRepository<Post, Integer> {

    @Query("""
        SELECT new com.cg.socialmedia.dto.TrendingDTO(
            p.postID,
            p.content,
            p.timestamp,
            u.userID,
            u.username,
            u.email,
            COUNT(DISTINCT l),
            COUNT(DISTINCT c)
        )
        FROM Post p
        JOIN p.user u
        LEFT JOIN p.likes l
        LEFT JOIN p.comments c
        WHERE LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
        GROUP BY p.postID, p.content, p.timestamp,
                 u.userID, u.username, u.email
        ORDER BY (COUNT(DISTINCT l) + COUNT(DISTINCT c)) DESC
    """)
    Page<TrendingDTO> findTrendingByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable
    );

    @Query("""
        SELECT COUNT(p)
        FROM Post p
        WHERE LOWER(p.content) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
    long countByKeyword(@Param("keyword") String keyword);
}
