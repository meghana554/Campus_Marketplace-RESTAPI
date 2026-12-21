package com.campus.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.campus.dto.ProfileDto;
import com.campus.entity.Profile;

import com.campus.exception.AppException;
import com.campus.repo.ProfileRepo;

import com.campus.request.ProfileRequest;
import com.campus.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService{
	
	@Autowired
	private ProfileRepo prepo;
	
	
	
	private final ModelMapper Mapper;

	public ProfileServiceImpl(ModelMapper Mapper) {
	    this.Mapper = Mapper;
	}

	@Override
	public ProfileDto createProfile(Integer userId, ProfileRequest req) {
		
		if(prepo.findByUserId(userId).isPresent()) {
			throw new AppException("profile already exists", HttpStatus.CONFLICT);
		}
		Profile profile=Mapper.map(req, Profile.class);
		profile.setUserId(userId);
		profile=prepo.save(profile);
		ProfileDto dto=Mapper.map(profile, ProfileDto.class);
		return dto;
	}

	@Override
	public ProfileDto getProfileByUserId(Integer userId) {
		
		Profile profile=prepo.findByUserId(userId).orElseThrow(()->new AppException("profile not found", HttpStatus.NOT_FOUND));
		ProfileDto dto=Mapper.map(profile, ProfileDto.class);
		
		return dto;
	}

	@Override
	public ProfileDto updateProfile(Integer userId, ProfileRequest req) {
	    
		Profile profile=prepo.findByUserId(userId).orElseThrow(()->new AppException("profile not found", HttpStatus.NOT_FOUND));
		Mapper.map(req, profile);
	    profile=prepo.save(profile);
		ProfileDto dto=Mapper.map(profile, ProfileDto.class);
		
		return dto;
	}

	@Override
	public void deleteProfile(Integer userId) {
		
		Profile profile = prepo.findByUserId(userId)
	            .orElseThrow(() -> new AppException(
	                    "Profile not found", HttpStatus.NOT_FOUND));

	    prepo.delete(profile);


		
	}

}
