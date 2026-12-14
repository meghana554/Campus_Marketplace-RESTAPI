package com.campus.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class AppException extends RuntimeException{
	
	private HttpStatus httpstatus;
	
	public AppException(String message, HttpStatus httpstatus) {
		super(message);
		this.httpstatus=httpstatus;
		
	}
	
	

}
