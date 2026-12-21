package com.campus.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.campus.entity.User;

public interface UserRepo extends JpaRepository<User,Integer> {
	
	Optional<User> findByEmail(String email);
	
    boolean existsByEmail(String email);
	

}
