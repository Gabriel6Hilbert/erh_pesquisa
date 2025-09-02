package com.erhemunerar.security;

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.erhemunerar.domain.Role;

public class UserSS implements UserDetails {
	private static final long serialVersionUID = 1L;
	
	private String id;
	private String uid;
	private String email;
	private String username;
	private String password;
	//private Collection<? extends GrantedAuthority> roles;
	private Set<Role> roles;
	
	public UserSS() {
	}
	
	public UserSS(String id, String uid, String email, String username, String password, Set<Role> role) {
		super();
		this.id = id;
		this.uid = uid;
		this.email = email;
		this.password = password;
		this.username = username;
		//this.roles = role.stream().map(x -> new SimpleGrantedAuthority(x.toString())).collect(Collectors.toSet());
		this.roles = role;
	}

	public String getId() {
		return id;
	}
	
	public String getUid() {
		return uid;
	}
	
	/*
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return roles;
	}
	*/
	
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return roles.stream().map(x -> new SimpleGrantedAuthority(x.toString())).collect(Collectors.toSet());
	}
	
	public String getEmail() {
		return email;
	}

	@Override
	public String getPassword() {
		return password;
	}

	@Override
	public String getUsername() {
		return username;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
	
	public boolean hasRole(Role role) {
		return getAuthorities().contains(new SimpleGrantedAuthority(role.toString()));
	}
}