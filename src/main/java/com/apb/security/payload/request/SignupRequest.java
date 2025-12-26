/**
 * 
 */
package com.apb.security.payload.request;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 
 */
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class SignupRequest {

	public String username;
	public String email;
	public String password;
	public Set<String> role;

}
