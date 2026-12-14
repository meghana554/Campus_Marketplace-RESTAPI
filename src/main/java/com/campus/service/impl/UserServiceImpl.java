package com.campus.service.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import com.campus.dto.UserDto;
import com.campus.entity.User;
import com.campus.repo.UserRepo;
import com.campus.request.RegisterRequest;
import com.campus.service.UserService;

public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepo urepo;
	
	private final ModelMapper mapper;
	
	public UserServiceImpl(ModelMapper mapper) {
		this.mapper=mapper;
	}

	@Override
	public UserDto register(RegisterRequest req) {
		
		User alreadyExist=urepo.findByEmail(req.getEmail()).orElseThrow()
	}

	@Override
	public UserDto login() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<UserDto> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto updateUser(Integer userId, RegisterRequest req) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(Integer userId) {
		// TODO Auto-generated method stub
		
	}
	

}
