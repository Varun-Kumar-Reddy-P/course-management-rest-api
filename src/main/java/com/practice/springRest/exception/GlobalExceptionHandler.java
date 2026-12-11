package com.practice.springRest.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

//@ControllerAdvice: 					Tells Spring this class handles exceptions across controllers.
//@ExceptionHandler(Exception.class): 	Handles exceptions of type Exception and its subclasses.
//Exception ex: 						Receives the exception that occurred.
//ex.getMessage(): 						Gets the exception message.
//ResponseEntity<String>: 				Returns the error message as the response body.
//HttpStatus.INTERNAL_SERVER_ERROR: 	Returns HTTP status 500.


@ControllerAdvice
public class GlobalExceptionHandler {
	
	
//	handleException Handles exceptions where we explicitly specify an HTTP status.
//	Examples:
//	- Course not found → 404
//	- Bad request → 400
//	- Unauthorized → 401
	
//	@ExceptionHandler
//	public ResponseEntity<String> handleException(ResponseStatusException ex){
//		return new ResponseEntity<>(ex.getMessage(), ex.getStatusCode() );
//	}
	
	
//	handleGeneralException Handles unexpected exceptions, such as:
//		- NullPointerException
//		- IndexOutOfBoundsException
//		- Other unhandled exceptions
	
//	@ExceptionHandler
//	public ResponseEntity<String> handleGeneralException(Exception ex){
//		return new ResponseEntity<>(ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
//	}
	

	
//	Creating a custom ErrorResponse
//	1. Why do we need it?
//	Currently, our exception handler returns only a string:Course not found, etc
//	Instead, we want to return structured JSON containing:
//	- message – description of the error.
//	- status – HTTP status code.
//	- timestamp – when the error occurred
	
	
	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ErrorResponse> handleException(ResponseStatusException ex){
		ErrorResponse error = new ErrorResponse(ex.getReason(), ex.getStatusCode().value(), LocalDateTime.now());
		return new ResponseEntity<>(error, ex.getStatusCode());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex){
		ErrorResponse error = new ErrorResponse("Something went wrong" ,HttpStatus.INTERNAL_SERVER_ERROR.value(), LocalDateTime.now());
		return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
}
