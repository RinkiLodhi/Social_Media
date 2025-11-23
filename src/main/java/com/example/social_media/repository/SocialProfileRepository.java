package com.example.social_media.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.social_media.model.SocialProfile;
@Repository
public interface SocialProfileRepository extends JpaRepository<SocialProfile,Long> {

}
