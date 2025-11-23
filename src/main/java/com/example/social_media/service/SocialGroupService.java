package com.example.social_media.service;

import java.util.List;
import com.example.social_media.model.SocialGroup;

public interface SocialGroupService {
	  SocialGroup createGroup(SocialGroup group); // Create group
	    List<SocialGroup> getAllGroups();// Read all groups
	    SocialGroup getGroupById(Long id); // Read single group

}
