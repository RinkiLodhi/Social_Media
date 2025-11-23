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

import com.example.social_media.model.SocialGroup;
import com.example.social_media.service.SocialGroupService;

@RestController
@RequestMapping("/api/v1")
public class SocialGroupController {

    private final SocialGroupService groupService;
    public SocialGroupController(SocialGroupService groupService) {
        this.groupService = groupService;
    }
    // Create a new group
    @PostMapping("/groups")
    public ResponseEntity<SocialGroup> createGroup(@RequestBody SocialGroup group){
        SocialGroup savedGroup = groupService.createGroup(group);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedGroup);
    }

    // Get all groups
    @GetMapping("/groups")
    public ResponseEntity<List<SocialGroup>> getAllGroups(){
        List<SocialGroup> groups = groupService.getAllGroups();
        return ResponseEntity.ok(groups);
    }
    
    // Get group by ID
    @GetMapping("/groups/{id}")
    public ResponseEntity<SocialGroup> getGroupById(@PathVariable Long id){
        SocialGroup group = groupService.getGroupById(id);
        return ResponseEntity.ok(group);
    }
}
