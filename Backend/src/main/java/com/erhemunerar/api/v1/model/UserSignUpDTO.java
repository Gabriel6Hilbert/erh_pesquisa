package com.erhemunerar.api.v1.model;

import java.io.Serializable;

import lombok.Data;

@Data
public class UserSignUpDTO implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String password;
	private String name;
	private String email;
	
}
