package com.example.social_media.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class SocialGroup {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String groupName;
	private String groupAbout;
	
	
	
	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getGroupName() {
		return groupName;
	}



	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}



	public String getGroupAbout() {
		return groupAbout;
	}



	public void setGroupAbout(String groupAbout) {
		this.groupAbout = groupAbout;
	}

	public List<SocialUser> getUsers() {
		return users;
	}

	public void setUsers(List<SocialUser> users) {
		this.users = users;
	}

	@ManyToMany
	private List<SocialUser> users;

}
