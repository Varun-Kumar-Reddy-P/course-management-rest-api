package com.practice.springRest.exception;

import java.time.LocalDateTime;

//	Creating a custom ErrorResponse
//	1. Why do we need it?
//	Currently, our exception handler returns only a string:Course not found, etc
//	Instead, we want to return structured JSON containing:
//	- message – description of the error.
//	- status – HTTP status code.
//	- timestamp – when the error occurred


//	Field		Purpose				Example

//	message		Error description	Course not found
//	status		HTTP status code	404
//	timestamp	Time of error		2026-11-11T15:30:00


public class ErrorResponse {
	
	private String message;
	private int status;
	private LocalDateTime timestamp;
	
	public ErrorResponse() {
	}
	
	public ErrorResponse(String message, int status, LocalDateTime timestamp) {
		super();
		this.message = message;
		this.status = status;
		this.timestamp = timestamp;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	
	
	
	
}
