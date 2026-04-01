package com.cg.socialmedia.dto;

import java.time.LocalDateTime;

public class CommentDTO {

    private Integer commentID;
    private String commentText;
    private LocalDateTime timestamp;

    private Integer userID;
    private String username;

    private Integer postID;

    
    private Integer likeCount;

    public CommentDTO(Integer commentID, String commentText, LocalDateTime timestamp,
                      Integer userID, String username,
                      Integer postID, Integer likeCount) {
        this.commentID = commentID;
        this.commentText = commentText;
        this.timestamp = timestamp;
        this.userID = userID;
        this.username = username;
        this.postID = postID;
        this.likeCount = likeCount;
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

	public Integer getUserID() {
		return userID;
	}

	public void setUserID(Integer userID) {
		this.userID = userID;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public Integer getPostID() {
		return postID;
	}

	public void setPostID(Integer postID) {
		this.postID = postID;
	}

	public Integer getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(Integer likeCount) {
		this.likeCount = likeCount;
	}
    
    

}