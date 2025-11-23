package com.example.social_media.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.social_media.model.SocialPost;
import com.example.social_media.service.SocialPostService;

@RestController
@RequestMapping("/api/v1")
public class SocialPostController {
	
	 private final SocialPostService postService;

	    public SocialPostController(SocialPostService postService) {
	        this.postService = postService;
	    }

	    // Create Post for a user
	    @PostMapping("/user/{userId}")
	    public ResponseEntity<SocialPost> createPost(@PathVariable Long userId, @RequestBody SocialPost post) {
	        SocialPost savedPost = postService.createPost(userId, post);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedPost);
	    }
	    
	 // Get post by id
	    @GetMapping("/{id}")
	    public ResponseEntity<SocialPost> getPostById(@PathVariable Long id) {
	        SocialPost post = postService.getPostById(id);
	        return ResponseEntity.ok(post);
	    }

}
