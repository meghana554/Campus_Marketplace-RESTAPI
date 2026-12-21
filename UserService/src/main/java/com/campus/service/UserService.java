package com.campus.service;

import java.util.List;

import com.campus.dto.UserDto;
import com.campus.request.LoginRequest;
import com.campus.request.RegisterRequest;

public interface UserService {
	
	public UserDto register(RegisterRequest req);
	
	public UserDto login(LoginRequest req);
	
	public UserDto getUserById(Integer userId);
	
	public List<UserDto> getAll();
	
	public UserDto updateUser(Integer userId, RegisterRequest req);
	
	public void deleteUser(Integer userId);

}
