package com.campus.request;

import com.campus.enumm.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RegisterRequest {
	
	@NotBlank(message = "fullname is required")
	private String fullName;
	
	@Email(message = "enter valid email")
	@NotBlank(message = "email is required") 
	private String email;
	
	@NotBlank(message = "password is required")
	private String password;
	
	private Role role;
	

}
