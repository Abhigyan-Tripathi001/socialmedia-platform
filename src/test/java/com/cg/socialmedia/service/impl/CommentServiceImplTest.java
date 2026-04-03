package com.cg.socialmedia.socialmedia.service.impl;

import com.cg.socialmedia.dto.CommentDTO;
import com.cg.socialmedia.entity.Comment;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;
import com.cg.socialmedia.exception.CommentNotFoundException;
import com.cg.socialmedia.repository.CommentRepository;
import com.cg.socialmedia.repository.PostRepository;
import com.cg.socialmedia.repository.UserRepository;
import com.cg.socialmedia.service.ICommentService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CommentServiceImplTest {

    @Autowired
    private ICommentService commentService;

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @BeforeEach
    void setup() {
        commentRepository.deleteAll();
        postRepository.deleteAll();
        userRepository.deleteAll();

        User user1 = new User();
        user1.setUserID(1);
        user1.setUsername("User1");

        User user2 = new User();
        user2.setUserID(2);
        user2.setUsername("User2");

        userRepository.save(user1);
        userRepository.save(user2);

        Post post = new Post();
        post.setPostID(1);
        post.setContent("Test Post");
        post.setUser(user1);
        post.setTimestamp(LocalDateTime.now());

        postRepository.save(post);

        Comment c1 = new Comment();
        c1.setCommentID(1);
        c1.setUser(user1);
        c1.setPost(post);
        c1.setCommentText("Nice post");
        c1.setTimestamp(LocalDateTime.now());

        Comment c2 = new Comment();
        c2.setCommentID(2);
        c2.setUser(user2);
        c2.setPost(post);
        c2.setCommentText("Great!");
        c2.setTimestamp(LocalDateTime.now());

        commentRepository.save(c1);
        commentRepository.save(c2);
    }

    @Test
    void testGetCommentsOfPost() {
        List<CommentDTO> comments = commentService.getCommentsOfPost(1, 1);

        assertNotNull(comments);
        assertEquals(2, comments.size());
    }

    @Test
    void testCommentContentCheck() {
        List<CommentDTO> comments = commentService.getCommentsOfPost(1, 1);

        boolean hasNice = comments.stream()
                .anyMatch(c -> c.getCommentText().equals("Nice post"));

        assertTrue(hasNice);
    }

    @Test
    void testComments_NotFound() {
        assertThrows(CommentNotFoundException.class, () -> {
            commentService.getCommentsOfPost(1, 99);
        });
    }
}