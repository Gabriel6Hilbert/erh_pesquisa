package com.erhemunerar.service.exceptions;
public class CanNotCreateException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public CanNotCreateException(String msg) {
		super(msg);
	}
	
	public CanNotCreateException(String msg, Throwable cause) {
		super(msg, cause);
	}

}