package com.erhemunerar.service.exceptions;
public class CanNotDeleteException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public CanNotDeleteException(String msg) {
		super(msg);
	}
	
	public CanNotDeleteException(String msg, Throwable cause) {
		super(msg, cause);
	}

}