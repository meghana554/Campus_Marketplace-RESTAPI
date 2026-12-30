package com.campus.controller;

import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.campus.dto.ProfileDto;
import com.campus.request.ProfileRequest;
import com.campus.response.ApiResponse;
import com.campus.service.ProfileService;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/profile")
public class ProfileController {
	
	@Autowired
	private ProfileService pservice;
	
	@PostMapping(value = "/{userId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> createProfile(@PathVariable Integer userId,@Valid @ModelAttribute ProfileRequest req){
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
	
	@PutMapping(value = "/{userId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateProfile(
	        @PathVariable Integer userId,
	        @RequestPart(required = false) String phoneNumber,
	        @RequestPart(required = false) String address,
	        @RequestPart(required = false) MultipartFile profileImage) {

	    ProfileRequest req = new ProfileRequest();
	    req.setPhoneNumber(phoneNumber);
	    req.setAddress(address);
	    req.setProfileImage(profileImage);

	    ProfileDto dto = pservice.updateProfile(userId, req);

	    ApiResponse<ProfileDto> resp = new ApiResponse<>(
	            "profile updated successfully", dto, HttpStatus.OK);

	    return new ResponseEntity<>(resp, HttpStatus.OK);
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<?>deleteProfile(@PathVariable Integer userId){
		pservice.deleteProfile(userId);
		ApiResponse<String> resp=new ApiResponse<String>("profile deleted successfully", null, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
	}
	

}
