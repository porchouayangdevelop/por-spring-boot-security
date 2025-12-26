/**
 * 
 */
package com.apb.security.payload.response;

import java.util.List;

import com.apb.security.models.Roles;
import lombok.*;

/**
 * 
 */
@ToString

public class UserInfoResponse {
	
	private Long id;
	private String username;
	private String email;
	private List<Roles> roles;


	public UserInfoResponse(Long id, String username, String email, List<Roles> roles) {
		super();
		this.id = id;
    this.username = username;
    this.email = email;
    this.roles = roles;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public List<Roles> getRoles() {
		return roles;
	}

	public void setRoles(List<Roles> roles) {
		this.roles = roles;
	}
}
