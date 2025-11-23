package com.example.social_media.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.social_media.model.SocialPost;
import com.example.social_media.model.SocialUser;
import com.example.social_media.repository.SocialPostRepository;
import com.example.social_media.repository.SocialUserRepository;

@Service
public class SocialPostServiceImpl implements SocialPostService{
	
	 private final SocialPostRepository postRepository;
	    private final SocialUserRepository userRepository;

	    public SocialPostServiceImpl(SocialPostRepository postRepository, SocialUserRepository userRepository) {
	        this.postRepository = postRepository;
	        this.userRepository = userRepository;
	    }


	@Override
	public SocialPost createPost(Long userId, SocialPost post) {
		 SocialUser user = userRepository.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

	        // Post ke saath user link karna
	        post.setSocialUser(user);
	        return postRepository.save(post);
	}

	@Override
	public List<SocialPost> getAllPosts() {
		 return postRepository.findAll();
	}

	@Override
	public SocialPost getPostById(Long id) {
		return postRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
	}

}
