package com.cg.socialmedia.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table(
		name = "users"
)
public class User {
	@Id
	@Column(
			name = "userID"
	)
	private Integer userID;
	private String username;
	private String email;
	private String password;
	@Lob
	@Column(
			name = "profile_picture"
	)
	private byte[] profilePicture;
	@OneToMany(
			mappedBy = "user",
			cascade = {CascadeType.ALL}
	)
	@JsonIgnore
	private List<Post> posts;
	@OneToMany(
			mappedBy = "user",
			cascade = {CascadeType.ALL}
	)
	@JsonIgnore
	private List<Comment> comments;
	@OneToMany(
			mappedBy = "user",
			cascade = {CascadeType.ALL}
	)
	@JsonIgnore
	private List<Like> likes;

	public User() {
	}

	public User(Integer userID, String username, String email, String password, byte[] profilePicture, List<Post> posts, List<Comment> comments, List<Like> likes) {
		this.userID = userID;
		this.username = username;
		this.email = email;
		this.password = password;
		this.profilePicture = profilePicture;
		this.posts = posts;
		this.comments = comments;
		this.likes = likes;
	}

	public Integer getUserID() {
		return this.userID;
	}

	public void setUserID(Integer userID) {
		this.userID = userID;
	}

	public String getUsername() {
		return this.username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return this.password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public byte[] getProfilePicture() {
		return this.profilePicture;
	}

	public void setProfilePicture(byte[] profilePicture) {
		this.profilePicture = profilePicture;
	}

	public List<Post> getPosts() {
		return this.posts;
	}

	public void setPosts(List<Post> posts) {
		this.posts = posts;
	}

	public List<Comment> getComments() {
		return this.comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}

	public List<Like> getLikes() {
		return this.likes;
	}

	public void setLikes(List<Like> likes) {
		this.likes = likes;
	}
}