package com.example.social_media.service;

import java.util.List;

import com.example.social_media.model.SocialProfile;

public interface SocialProfileService {
	SocialProfile createProfile(SocialProfile profile);  // Create
    List<SocialProfile> getAllProfiles();                // Read all
    SocialProfile getProfileById(Long id);               // Read by id
}
