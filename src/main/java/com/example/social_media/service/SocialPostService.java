package com.example.social_media.service;

import java.util.List;

import com.example.social_media.model.SocialPost;

public interface SocialPostService {
	
	 SocialPost createPost(Long userId, SocialPost post);  // Post create karne ke liye
	    List<SocialPost> getAllPosts();                       // Sab posts fetch karne ke liye
	    SocialPost getPostById(Long id);                      // Single post fetch by id
	

}
