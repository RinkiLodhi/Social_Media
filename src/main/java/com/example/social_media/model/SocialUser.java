package com.example.social_media.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class SocialUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank
	private String password;
	
	@OneToOne
	@JoinColumn(name = "profile_id")
	private SocialProfile socialProfile;
	
	
	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public SocialProfile getSocialProfile() {
		return socialProfile;
	}


	public void setSocialProfile(SocialProfile socialProfile) {
		this.socialProfile = socialProfile;
	}


	public List<SocialPost> getPosts() {
		return posts;
	}


	public void setPosts(List<SocialPost> posts) {
		this.posts = posts;
	}


	@OneToMany(mappedBy = "socialUser")
	private List<SocialPost> posts;


		
	

}
