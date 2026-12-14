package com.campus.request;

import com.campus.enumm.Role;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterRequest {
	
	private String fullName;
	
	private String email;
	
	private String password;
	
	private Role role;
	

}
