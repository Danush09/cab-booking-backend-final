package com.cabsystem.admin.controller;
 
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;
 
@RestController
@RequestMapping("/api/admin")
public class AdminDashboardController {
 
    private final RestTemplate restTemplate;
    
 
    public AdminDashboardController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
 
    // ======================================================
    // USERS
    // ======================================================
 
    @GetMapping("/users")
    public Object getAllUsers(@RequestHeader("Authorization") String token) {
 
        return forwardRequest(
                "http://user-service/api/users/admin/users",
                HttpMethod.GET,
                token
        );
    }
    @GetMapping("/users/{id}")
    public Object getUserById(@PathVariable Long id,
                              @RequestHeader("Authorization") String token) {
 
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
 
        HttpEntity<String> entity = new HttpEntity<>(headers);
 
        ResponseEntity<Object> response = restTemplate.exchange(
                "http://user-service/api/users/admin/users/" + id,
                HttpMethod.GET,
                entity,
                Object.class
        );
 
        return response.getBody();
    }
 
    // ======================================================
    // DRIVERS
    // ======================================================
 
    @GetMapping("/drivers")
    public Object getAllDrivers(@RequestHeader("Authorization") String token) {
 
        return forwardRequest(
                "http://driver-service/api/drivers/admin/drivers",
                HttpMethod.GET,
                token
        );
    }
 
    @GetMapping("/drivers/{id}")
    public Object getDriverById(@PathVariable Long id,
                                @RequestHeader("Authorization") String token) {
 
        return forwardRequest(
                "http://driver-service/api/drivers/admin/drivers/" + id,
                HttpMethod.GET,
                token
        );
    }
 
    // ======================================================
    // PAYMENT DASHBOARD
    // ======================================================
 
    @GetMapping("/dashboard/total-commission")
    public Double getTotalCommission(@RequestHeader("Authorization") String token) {
 
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
 
        HttpEntity<String> entity = new HttpEntity<>(headers);
 
        ResponseEntity<Double> response = restTemplate.exchange(
                "http://payment-service/api/payments/admin/commission/total",
                HttpMethod.GET,
                entity,
                Double.class
        );
 
        return response.getBody();
    }
 
    // ======================================================
    // COMMON FORWARD METHOD
    // ======================================================
 
    
    private Object forwardRequest(String url,
                                  HttpMethod method,
                                  String token) {
     
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", token);
     
            HttpEntity<String> entity = new HttpEntity<>(headers);
     
            ResponseEntity<Object> response = restTemplate.exchange(
                    url,
                    method,
                    entity,
                    Object.class
            );
     
            return response.getBody();
     
        } catch (HttpStatusCodeException ex) {
            // This will return EXACT error response body from driver-service/user-service
            return ex.getResponseBodyAsString();
        }
    }
}

