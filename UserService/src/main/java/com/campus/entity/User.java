package com.campus.entity;

import com.campus.enumm.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer userId;
	
	
	@Column(nullable = false,length = 100)
	private String fullName;
	
	
	@Column(nullable = false,unique = true,length = 100)
	
	private String email;
	

	@Column(nullable = false,length = 100)
	private String password; 
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Role role=Role.STUDENT;
	
//    @OneToOne(mappedBy = "user", fetch = FetchType.LAZY)
//    private Profile profile;
	
	

}
