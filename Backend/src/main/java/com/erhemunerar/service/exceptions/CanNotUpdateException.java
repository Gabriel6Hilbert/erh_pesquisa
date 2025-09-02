package com.erhemunerar.service.exceptions;
public class CanNotUpdateException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public CanNotUpdateException(String msg) {
		super(msg);
	}
	
	public CanNotUpdateException(String msg, Throwable cause) {
		super(msg, cause);
	}

}