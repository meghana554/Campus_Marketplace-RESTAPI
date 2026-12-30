package com.campus.dto;

import com.campus.enumm.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileDto {
	
	private Integer profileId;

    private String phoneNumber;

    private String address;

    private String profileImage;

    private Integer userId;
    
    private String fullName;
    
    private String email;
    
    private Role role;
    

}
