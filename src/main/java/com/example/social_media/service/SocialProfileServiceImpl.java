package com.example.social_media.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.social_media.model.SocialProfile;
import com.example.social_media.repository.SocialProfileRepository;

@Service
public class SocialProfileServiceImpl implements SocialProfileService {
	 private final SocialProfileRepository profileRepository;

	    public SocialProfileServiceImpl(SocialProfileRepository profileRepository) {
	        this.profileRepository = profileRepository;
	    }

		@Override
		public SocialProfile createProfile(SocialProfile profile) {
			 return profileRepository.save(profile);
		}

		@Override
		public List<SocialProfile> getAllProfiles() {
			  return profileRepository.findAll();
			
		}

		@Override
		public SocialProfile getProfileById(Long id) {
			return profileRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Profile not found with id: " + id));
		}
 
}
