package com.example.social_media.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity

public class SocialPost {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	@NotBlank
	private String postCaption;
	@NotBlank
	private String postDescription;
	
	
	
	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getPostCaption() {
		return postCaption;
	}



	public void setPostCaption(String postCaption) {
		this.postCaption = postCaption;
	}



	public String getPostDescription() {
		return postDescription;
	}



	public void setPostDescription(String postDescription) {
		this.postDescription = postDescription;
	}



	public SocialUser getSocialUser() {
		return socialUser;
	}



	public void setSocialUser(SocialUser socialUser) {
		this.socialUser = socialUser;
	}



	@ManyToOne
	private SocialUser socialUser;
	
}
