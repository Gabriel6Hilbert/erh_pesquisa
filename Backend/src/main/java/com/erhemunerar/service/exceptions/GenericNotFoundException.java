package com.erhemunerar.service.exceptions;
public class GenericNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public GenericNotFoundException(String msg) {
		super(msg);
	}
	
	public GenericNotFoundException(String msg, Throwable cause) {
		super(msg, cause);
	}

}