package com.erhemunerar.service.exceptions;
public class UserAuthorizationNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public UserAuthorizationNotFoundException(String msg) {
		super(msg);
	}
	
	public UserAuthorizationNotFoundException(String msg, Throwable cause) {
		super(msg, cause);
	}

}