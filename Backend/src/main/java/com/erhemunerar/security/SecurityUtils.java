package com.erhemunerar.security;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import com.erhemunerar.service.UserDetailsServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.util.WebUtils;

@Component
public class SecurityUtils {

	@Autowired
	HttpServletRequest request;
	@Autowired
	UserDetailsServiceImpl userDetailsService;

	public String getTokenFromRequest(HttpServletRequest request) {
		String token = null;
		Cookie cookieToken = WebUtils.getCookie(request, "token");
		if (cookieToken != null) {
			token = cookieToken.getValue();
		} else {
			String bearerToken = request.getHeader("Authorization");
			if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
				token = bearerToken.substring(7, bearerToken.length());
			}
		}
		return token;
	}

	public UserSS getPrincipal() {
		SecurityContext securityContext = SecurityContextHolder.getContext();
		UserSS principal = (UserSS)securityContext.getAuthentication().getPrincipal();
		return principal;
	}		
}