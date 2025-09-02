package com.erhemunerar.service;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.erhemunerar.domain.Role;
import com.erhemunerar.domain.User;
import com.erhemunerar.repository.UserRepo;
import com.erhemunerar.security.JWTUtil;
import com.erhemunerar.security.UserSS;

import io.jsonwebtoken.Claims;

@Service
public class UserDetailsServiceImpl  implements UserDetailsService {

	private UserRepo repo;
	private JWTUtil jwtUtil;
	
	public UserDetailsServiceImpl(UserRepo repo, JWTUtil jwtUtil) {
		super();
		this.jwtUtil = jwtUtil;
		this.repo = repo;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		User user = repo.findByEmail(email).orElseThrow(() -> 
		new UsernameNotFoundException("Não foi possível encontrar o email informado: " + email));
		return new UserSS(user.getId(), user.getUid(), user.getEmail(), user.getEmail(), user.getPassword(), user.getRoles());
	}
	
	public UserDetails loadUserByToken(String token){
		Claims c = jwtUtil.getClaims(token);
		
		UserSS user = null;
		
		Set<Role> setRoles = new HashSet<Role>();
		
		System.out.println(c.get("roles").toString());

		@SuppressWarnings("unchecked")
		List<LinkedHashMap<String, String>> listRoles = (List<LinkedHashMap<String, String>>)c.get("roles");
		for (LinkedHashMap<String, String> object : listRoles) {
			setRoles.add(Role.valueOf(object.get("authority")));
		}
		
		try {
			user = new UserSS( c.get("userId").toString(), (String)c.get("uuid"), (String)c.get("email"), (String)c.getSubject(), null, setRoles);
			//user = new UserSS( c.get("userId").toString(), (String)c.get("uuid"), (String)c.get("email"), (String)c.getSubject(), null, (Set<Role>)c.get("roles"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return user;
	}
}