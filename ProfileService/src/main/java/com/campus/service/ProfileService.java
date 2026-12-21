package com.campus.service;

import com.campus.dto.ProfileDto;
import com.campus.request.ProfileRequest;

public interface ProfileService {
	
	ProfileDto createProfile(Integer userId,ProfileRequest req);
	
	ProfileDto getProfileByUserId(Integer userId);
	
	ProfileDto updateProfile(Integer userId,ProfileRequest req);
	
	void deleteProfile(Integer userId);

}
