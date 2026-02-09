package com.cabsystem.driver.dto;

public class LoginResponse {
    private String token;
    private Long driverId;
    private String name;
    private String email;
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
