package com.example.social_media.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.social_media.model.SocialProfile;
import com.example.social_media.service.SocialProfileService;

@RestController
@RequestMapping("/api/v1")
public class SocialProfileController {

    private final SocialProfileService profileService;

    public SocialProfileController(SocialProfileService profileService) {
        this.profileService = profileService;
    }
   
    // Create profile
    @PostMapping("/profiles")
    public ResponseEntity<SocialProfile> createProfile(@RequestBody SocialProfile profile){
        SocialProfile savedProfile = profileService.createProfile(profile);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProfile);
    }

    // Get all profiles
    @GetMapping("/profiles")
    public ResponseEntity<List<SocialProfile>> getAllProfiles(){
        List<SocialProfile> profiles = profileService.getAllProfiles();
        return ResponseEntity.ok(profiles);
    }
    
    // Get profile by id
    @GetMapping("/profiles/{id}")
    public ResponseEntity<SocialProfile> getProfileById(@PathVariable Long id){
        SocialProfile profile = profileService.getProfileById(id);
        return ResponseEntity.ok(profile);
    }
}
