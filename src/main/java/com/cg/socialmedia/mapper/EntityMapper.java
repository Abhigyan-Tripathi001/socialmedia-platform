package com.cg.socialmedia.mapper;

import com.cg.socialmedia.dto.CommentDTO;
import com.cg.socialmedia.dto.LikeDTO;
import com.cg.socialmedia.dto.PostDTO;
import com.cg.socialmedia.dto.UserDTO;
import com.cg.socialmedia.entity.Comment;
import com.cg.socialmedia.entity.Like;
import com.cg.socialmedia.entity.Post;
import com.cg.socialmedia.entity.User;

public class EntityMapper {
	
    public static UserDTO toUserDTO(User u) {
        return new UserDTO(u.getUserID(), u.getUsername(), u.getEmail(), u.getPosts() != null ? u.getPosts().size() : 0, u.getPosts() != null ? u.getPosts().size() : 0);
    }
    
 

    public static PostDTO toPostDTO(Post p) {
        return new PostDTO(
                p.getPostID(),
                p.getContent(),
                p.getTimestamp(),
                p.getUser().getUserID(),
                p.getUser().getUsername(),
                p.getLikes() != null ? p.getLikes().size() : 0,      
                p.getComments() != null ? p.getComments().size() : 0 
        );
    }
    
    public static CommentDTO toCommentDTO(Comment c) {
        return new CommentDTO(
                c.getCommentID(),
                c.getCommentText(),
                c.getTimestamp(),
                c.getUser().getUserID(),
                c.getUser().getUsername(),
                c.getPost().getPostID(),
                0
        );
    }

    public static LikeDTO toLikeDTO(Like l) {
        return new LikeDTO(
                l.getLikeID(),
                l.getTimestamp(),
                l.getUser().getUserID(),
                l.getUser().getUsername(),
                l.getPost().getPostID(),
                l.getUser().getEmail() // extra field
        );
    }
}


