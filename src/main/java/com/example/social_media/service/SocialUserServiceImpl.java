package com.example.social_media.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.social_media.model.SocialUser;
import com.example.social_media.repository.SocialUserRepository;

@Service
public class SocialUserServiceImpl implements SocialUserService {

	 private final SocialUserRepository userRepository;
	 
	 //constructor injection
	 public SocialUserServiceImpl(SocialUserRepository userRepository) {
		 this.userRepository = userRepository;
		 
	 }
	 
	@Override
	public SocialUser createUser(SocialUser user) {
		//business logic:user ko save karna
		return userRepository.save(user);
	}

	@Override
	public List<SocialUser> getAllUsers() {
		// sab users fetch karna
		return userRepository.findAll();
	}

	@Override
	public SocialUser getUserById(Long id) {
	    // User fetch by ID, agar nahi mila to exception throw
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }
}

	
	


