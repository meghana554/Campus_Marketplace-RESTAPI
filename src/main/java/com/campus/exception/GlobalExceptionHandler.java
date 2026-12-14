package com.campus.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.campus.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(exception = AppException.class)
	public ResponseEntity<?> handleAppException(AppException exception){
		
		ApiResponse<?> resp=new ApiResponse<>(exception.getMessage(),
				null,
				exception.getHttpstatus());
		return new ResponseEntity<>(resp,exception.getHttpstatus());
	}
	

}
