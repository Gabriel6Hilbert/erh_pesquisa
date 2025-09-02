package com.erhemunerar.service.exceptions;
public class CategoriesNotFoundException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public CategoriesNotFoundException(String msg) {
		super(msg);
	}
	
	public CategoriesNotFoundException(String msg, Throwable cause) {
		super(msg, cause);
	}

}