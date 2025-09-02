package com.erhemunerar.service.exceptions;

public class EmailValidationException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public EmailValidationException(String msg) {
		super(msg);
	}
	
	public EmailValidationException(String msg, Throwable cause) {
		super(msg, cause);
	}

}