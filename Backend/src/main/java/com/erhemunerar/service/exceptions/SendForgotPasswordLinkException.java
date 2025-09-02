package com.erhemunerar.service.exceptions;
public class SendForgotPasswordLinkException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	public SendForgotPasswordLinkException(String msg) {
		super(msg);
	}
	
	public SendForgotPasswordLinkException(String msg, Throwable cause) {
		super(msg, cause);
	}

}