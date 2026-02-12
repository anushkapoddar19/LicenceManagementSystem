package org.lms.controller;

import jakarta.validation.Valid;
import org.lms.dto.request.AdminLoginRequest;
import org.lms.dto.request.CustomerLoginRequest;
import org.lms.dto.request.CustomerSignupRequest;
import org.lms.dto.response.AdminLoginResponse;
import org.lms.dto.response.CustomerLoginResponse;
import org.lms.dto.response.CustomerSignupResponse;
import org.lms.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AuthController {
    
    private final AuthService authService;
    
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    
    @PostMapping("/admin/login")
    public ResponseEntity<AdminLoginResponse> adminLogin(@Valid @RequestBody AdminLoginRequest request) {
        return ResponseEntity.ok(authService.adminLogin(request));
    }
    
    @PostMapping("/customer/login")
    public ResponseEntity<CustomerLoginResponse> customerLogin(@Valid @RequestBody CustomerLoginRequest request) {
        return ResponseEntity.ok(authService.customerLogin(request));
    }
    
    @PostMapping("/customer/signup")
    public ResponseEntity<CustomerSignupResponse> customerSignup(@Valid @RequestBody CustomerSignupRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.customerSignup(request));
    }
}
