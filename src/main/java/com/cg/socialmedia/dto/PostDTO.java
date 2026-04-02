package com.cg.socialmedia.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDateTime;

public class PostDTO {


	@JsonProperty("postId")
	private Integer postID;
    private String content;
    private LocalDateTime timestamp;

    private Integer userID;
    private String username;

    
    private Integer likeCount;
    private Integer commentCount;

    public PostDTO(Integer postID, String content, LocalDateTime timestamp,
                   Integer userID, String username,
                   Integer likeCount, Integer commentCount) {
        this.postID = postID;
        this.content = content;
        this.timestamp = timestamp;
        this.userID = userID;
        this.username = username;
        this.likeCount = likeCount;
        this.commentCount = commentCount;
    }

	public Integer getPostID() {
		return postID;
	}

	public void setPostID(Integer postID) {
		this.postID = postID;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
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

	public Integer getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(Integer likeCount) {
		this.likeCount = likeCount;
	}

	public Integer getCommentCount() {
		return commentCount;
	}

	public void setCommentCount(Integer commentCount) {
		this.commentCount = commentCount;
	}
    
    

    
}