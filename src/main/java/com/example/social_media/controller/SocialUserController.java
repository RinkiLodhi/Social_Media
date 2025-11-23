package com.example.social_media.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.social_media.model.SocialUser;
import com.example.social_media.service.SocialUserService;

@RestController
@RequestMapping("/api/v1")
public class SocialUserController {
	@Autowired
	private  SocialUserService  socialUserService;
	

	public SocialUserController(SocialUserService socialUserService) {
	    this.socialUserService = socialUserService;
	}
   @PostMapping("/users")
   public ResponseEntity<SocialUser> createUser(@RequestBody SocialUser socialUser){	   
	   SocialUser savedUser = socialUserService.createUser(socialUser);
	    return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
   }
   @GetMapping("/users")
   public ResponseEntity<List<SocialUser>> getAllUsers(){
       List<SocialUser> users = socialUserService.getAllUsers();
       return ResponseEntity.ok(users);
   }

   @GetMapping("/users/{id}")
   public ResponseEntity<SocialUser> getUserById(@PathVariable Long id){
       SocialUser user = socialUserService.getUserById(id);
       return ResponseEntity.ok(user);
   }
   
}
