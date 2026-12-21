package com.campus.dto;

import com.campus.enumm.Role;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserDto {
	
	private Integer userId;
	
	private String fullName;
	
	private String email;
	
	private Role role;

}
