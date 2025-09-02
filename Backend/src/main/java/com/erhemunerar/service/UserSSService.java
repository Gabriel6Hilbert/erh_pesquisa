package com.erhemunerar.service;

import org.springframework.security.core.context.SecurityContextHolder;

import com.erhemunerar.security.UserSS;

public class UserSSService {
	
	public static UserSS authenticated() {
		try {
			return (UserSS) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		}catch (Exception e) {
			return null;
		}
	}
	
	public static String getRoles() {
		try {
			return SecurityContextHolder.getContext().getAuthentication().getAuthorities().toString();
		}catch (Exception e) {
			return null;
		}
	}

}
