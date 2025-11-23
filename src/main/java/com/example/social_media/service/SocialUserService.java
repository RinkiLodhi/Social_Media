package com.example.social_media.service;

import java.util.List;

import com.example.social_media.model.SocialUser;

public interface SocialUserService {
	//user create karne ke liye
	SocialUser createUser(SocialUser user);
	
	//sub user fetch karne ke liye
	List<SocialUser> getAllUsers();
	
	SocialUser getUserById(Long id);
	
	
	
	

}
