package com.cabsystem.user.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class UserProfileResponse {
    private Long id;
    private String name;
    private String email;
    private String mobile;
    private Integer totalRides;
    private String profileImage;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getMobile() {
		return mobile;
	}
	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	public Integer getTotalRides() {
		return totalRides;
	}
	public void setTotalRides(Integer totalRides) {
		this.totalRides = totalRides;
	}
	public String getProfileImage() {
		return profileImage;
	}
	public void setProfileImage(String profileImage) {
		this.profileImage = profileImage;
	}
	public UserProfileResponse(Long id, String name, String email, String mobile, Integer totalRides,
			String profileImage) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.totalRides = totalRides;
		this.profileImage = profileImage;
	}
	public UserProfileResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "UserProfileResponse [id=" + id + ", name=" + name + ", email=" + email + ", mobile=" + mobile
				+ ", totalRides=" + totalRides + ", profileImage=" + profileImage + "]";
	}
    
    
}
