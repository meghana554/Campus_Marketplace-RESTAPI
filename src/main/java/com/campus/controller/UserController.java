package com.campus.controller;

import com.campus.config.AppConfig;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campus.dto.UserDto;
import com.campus.request.LoginRequest;
import com.campus.request.RegisterRequest;
import com.campus.response.ApiResponse;
import com.campus.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {
	
	private final AppConfig appConfig;
	@Autowired
	private UserService uservice;

	UserController(AppConfig appConfig) {
		this.appConfig = appConfig;
	}
	
	@PostMapping("/register")
	public ResponseEntity<?>register(@RequestBody RegisterRequest req){
		UserDto dto=uservice.register(req);
		
		ApiResponse<UserDto>resp=new ApiResponse<>("user registered successfully", dto, HttpStatus.CREATED);
		return new ResponseEntity<>(resp,HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?>login(@RequestBody LoginRequest req){
		
		UserDto dto=uservice.login(req);
		
		ApiResponse<UserDto>resp=new ApiResponse<>("login successfull", dto, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
		
	}
	
	@GetMapping("/{userId}")
	public ResponseEntity<?>getUserById(@PathVariable Integer userId){
		
		UserDto dto=uservice.getUserById(userId);
		
		ApiResponse<UserDto>resp=new ApiResponse<>("user retrieved successfully", dto, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<?>getAll(){
		
		List<UserDto>dtoList=uservice.getAll();
		
		ApiResponse<List<UserDto>>resp=new ApiResponse<List<UserDto>>("users retrieved successfully", dtoList, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<?>updateUser(@PathVariable Integer userId,@PathVariable RegisterRequest req){
		
		UserDto dto=uservice.updateUser(userId, req);
		
		ApiResponse<UserDto>resp=new ApiResponse<UserDto>("user updated successfully", dto, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<?>deleteuser(@PathVariable Integer userId){
		
		uservice.deleteUser(userId);
		
		ApiResponse<String>resp=new ApiResponse<String>("user deleted successfully", null, HttpStatus.OK);
		return new ResponseEntity<>(resp,HttpStatus.OK);
	}
	
	


}
