package com.campus.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campus.dto.ProfileDto;
import com.campus.request.ProfileRequest;
import com.campus.response.ApiResponse;
import com.campus.service.ProfileService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/profile")
public class ProfileController {
	
	@Autowired
	private ProfileService pservice;
	
	@PostMapping("/{userId}")
	public ResponseEntity<?> createProfile(@PathVariable Integer userId,@Valid @RequestBody ProfileRequest req){
		ProfileDto dto=pservice.createProfile(userId, req);
		ApiResponse<ProfileDto> resp=new ApiResponse<>("profile created successfully", dto, HttpStatus.CREATED);
		return new ResponseEntity<>(resp,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<?>getprofileByUserId(@PathVariable Integer userId){
		ProfileDto dto=pservice.getProfileByUserId(userId);
		ApiResponse<ProfileDto> resp=new ApiResponse<ProfileDto>("profile retrieved successfully", dto, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
		
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<?>updateProfile(@PathVariable Integer userId,@Valid @RequestBody ProfileRequest req){
		ProfileDto dto=pservice.updateProfile(userId, req);
		ApiResponse<ProfileDto>resp=new ApiResponse<ProfileDto>("profile updated successfully", dto, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<?>deleteProfile(@PathVariable Integer userId){
		pservice.deleteProfile(userId);
		ApiResponse<String> resp=new ApiResponse<String>("profile deleted successfully", null, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
	}
	

}
