package com.cg.socialmedia.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @Column(name = "commentID")
    private Integer commentID;

    @Column(name = "comment_text")
    private String commentText;

    private LocalDateTime timestamp;

    
    @ManyToOne
    @JoinColumn(name = "postID")
    private Post post;

    
    @ManyToOne
    @JoinColumn(name = "userID")
    private User user;
    
    public Comment() {
		// TODO Auto-generated constructor stub
	}

	public Comment(Integer commentID, String commentText, LocalDateTime timestamp, Post post, User user) {
		super();
		this.commentID = commentID;
		this.commentText = commentText;
		this.timestamp = timestamp;
		this.post = post;
		this.user = user;
	}

	public Integer getCommentID() {
		return commentID;
	}

	public void setCommentID(Integer commentID) {
		this.commentID = commentID;
	}

	public String getCommentText() {
		return commentText;
	}

	public void setCommentText(String commentText) {
		this.commentText = commentText;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
    

}