package com.cabsystem.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


public class UpdateProfileRequest {
    private String name;
    private String mobile;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public UpdateProfileRequest(String name, String mobile) {
		super();
		this.name = name;
		this.mobile = mobile;
	}
	public UpdateProfileRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "UpdateProfileRequest [name=" + name + ", mobile=" + mobile + "]";
	}
    
    
}
