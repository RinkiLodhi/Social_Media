package com.example.social_media.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.social_media.model.SocialGroup;
import com.example.social_media.repository.SocialGroupRepository;
@Service
public class SocialGroupServiceImpl implements SocialGroupService {
	 private final SocialGroupRepository groupRepository;

	    public SocialGroupServiceImpl(SocialGroupRepository groupRepository) {
	        this.groupRepository = groupRepository;
	    }


	@Override
	public SocialGroup createGroup(SocialGroup group) {
		  return groupRepository.save(group);
	}

	@Override
	public List<SocialGroup> getAllGroups() {
		  return groupRepository.findAll();
	}

	@Override
	public SocialGroup getGroupById(Long id) {
		 return groupRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Group not found with id: " + id));
	}

}
