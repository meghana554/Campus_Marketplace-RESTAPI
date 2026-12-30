package com.campus.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.entity.Profile;

public interface ProfileRepo extends JpaRepository<Profile, Integer> {
	
	Optional<Profile> findByUser_UserId(Integer userId);

}
