package com.campus.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.campus.dto.UserDto;
import com.campus.entity.User;
import com.campus.enumm.Role;
import com.campus.exception.AppException;
import com.campus.repo.UserRepo;
import com.campus.request.LoginRequest;
import com.campus.request.RegisterRequest;
import com.campus.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	private UserRepo urepo;
	
	private final ModelMapper mapper;
	
	public UserServiceImpl(ModelMapper mapper) {
		this.mapper=mapper;
	}

	@Override
	public UserDto register(RegisterRequest req) {
		
		urepo.findByEmail(req.getEmail())
				.ifPresent(u->
				{throw new AppException("user already exists", HttpStatus.CONFLICT);});
		
		User user=mapper.map(req, User.class);
		if(req.getRole()==null) {
			user.setRole(Role.STUDENT);
		}
		user=urepo.save(user);
		UserDto dto=mapper.map(user, UserDto.class);
		return dto;
	}
	

	@Override
	public UserDto login(LoginRequest req) {
		
		User alreadyExists=urepo.findByEmail(req.getEmail()).orElseThrow(()->new AppException("user not found", HttpStatus.NOT_FOUND));
		
		if(!alreadyExists.getPassword().equals(req.getPassword())) {
			throw new AppException("password incorrect", HttpStatus.UNAUTHORIZED);
			
			
		}
		UserDto dto=mapper.map(alreadyExists, UserDto.class);
		return dto;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		
		User user=urepo.findById(userId).orElseThrow(()-> new AppException("user not found", HttpStatus.NOT_FOUND));
		UserDto dto=mapper.map(user, UserDto.class);
		return dto;
	}

	@Override
	public List<UserDto> getAll() {
		
		List<User>uList=urepo.findAll();
		
		List<UserDto>dtoList=uList.stream().map(user->mapper.map(user, UserDto.class)).collect(Collectors.toList());


		
		return dtoList;
	}

	@Override
	public UserDto updateUser(Integer userId, RegisterRequest req) {
		
		User user=urepo.findById(userId).orElseThrow(()->new AppException("user not found", HttpStatus.NOT_FOUND));
		
		Optional<User> emailUser=urepo.findByEmail(req.getEmail());
		
		if(emailUser.isPresent() && !emailUser.get().getUserId().equals(userId)) {
			throw new AppException("email already in use", HttpStatus.CONFLICT);
		}
		
		user.setFullName(req.getFullName());
		user.setEmail(req.getEmail());
		user.setPassword(req.getPassword());
		
		user=urepo.save(user);
		
		UserDto dto=mapper.map(user, UserDto.class);
;		return dto;
	}

	@Override
	public void deleteUser(Integer userId) {
		
		User user=urepo.findById(userId).orElseThrow(()->new AppException("user not found", HttpStatus.NOT_FOUND));
		
		urepo.delete(user);
		
	}
	

}
