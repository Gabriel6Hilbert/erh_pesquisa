package com.erhemunerar.service.exceptions;
public class NullPostException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public NullPostException(String msg) {
		super(msg);
	}
	
	public NullPostException(String msg, Throwable cause) {
		super(msg, cause);
	}

}