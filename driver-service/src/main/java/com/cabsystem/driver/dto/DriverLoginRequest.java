package com.cabsystem.driver.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class DriverLoginRequest {
    private String email;
    private String password;
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "DriverLoginRequest [email=" + email + ", password=" + password + "]";
	}
	public DriverLoginRequest(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}
	public DriverLoginRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
    
    
}
