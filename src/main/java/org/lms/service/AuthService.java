package org.lms.service;

import org.lms.dto.request.AdminLoginRequest;
import org.lms.dto.request.CustomerLoginRequest;
import org.lms.dto.request.CustomerSignupRequest;
import org.lms.dto.request.SdkAuthRequest;
import org.lms.dto.response.AdminLoginResponse;
import org.lms.dto.response.CustomerLoginResponse;
import org.lms.dto.response.CustomerSignupResponse;
import org.lms.dto.response.SdkAuthResponse;
import org.lms.entity.Customer;
import org.lms.entity.SdkApiKey;
import org.lms.entity.User;
import org.lms.exception.BadRequestException;
import org.lms.exception.UnauthorizedException;
import org.lms.repository.CustomerRepository;
import org.lms.repository.SdkApiKeyRepository;
import org.lms.repository.UserRepository;
import org.lms.util.ApiKeyGenerator;
import org.lms.util.JwtUtil;
import org.lms.util.PasswordUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class AuthService {
    
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final SdkApiKeyRepository sdkApiKeyRepository;
    private final PasswordUtil passwordUtil;
    private final JwtUtil jwtUtil;
    private final ApiKeyGenerator apiKeyGenerator;
    
    public AuthService(UserRepository userRepository,
                      CustomerRepository customerRepository,
                      SdkApiKeyRepository sdkApiKeyRepository,
                      PasswordUtil passwordUtil,
                      JwtUtil jwtUtil,
                      ApiKeyGenerator apiKeyGenerator) {
        this.userRepository = userRepository;
        this.customerRepository = customerRepository;
        this.sdkApiKeyRepository = sdkApiKeyRepository;
        this.passwordUtil = passwordUtil;
        this.jwtUtil = jwtUtil;
        this.apiKeyGenerator = apiKeyGenerator;
    }
    
    public AdminLoginResponse adminLogin(AdminLoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        
        if (user.getRole() != User.Role.ADMIN) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        if (!passwordUtil.matches(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return AdminLoginResponse.success(token, user.getEmail(), jwtUtil.getExpirationInSeconds());
    }
    
    public CustomerLoginResponse customerLogin(CustomerLoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        
        if (user.getRole() != User.Role.CUSTOMER) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        if (!passwordUtil.matches(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        Customer customer = customerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new UnauthorizedException("Customer profile not found"));
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return CustomerLoginResponse.success(token, customer.getName(), customer.getPhone(), 
                jwtUtil.getExpirationInSeconds());
    }
    
    @Transactional
    public CustomerSignupResponse customerSignup(CustomerSignupRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }
        
        User user = User.builder()
                .email(request.email())
                .passwordHash(passwordUtil.encode(request.password()))
                .role(User.Role.CUSTOMER)
                .build();
        user = userRepository.save(user);
        
        Customer customer = Customer.builder()
                .user(user)
                .name(request.name())
                .phone(request.phone())
                .build();
        customer = customerRepository.save(customer);
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return CustomerSignupResponse.success(token, customer.getName(), customer.getPhone(),
                jwtUtil.getExpirationInSeconds());
    }
    
    @Transactional
    public SdkAuthResponse sdkAuth(SdkAuthRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UnauthorizedException("Invalid credentials"));
        
        if (user.getRole() != User.Role.CUSTOMER) {
            throw new UnauthorizedException("SDK authentication is only available for customers");
        }
        
        if (!passwordUtil.matches(request.password(), user.getPasswordHash())) {
            throw new UnauthorizedException("Invalid credentials");
        }
        
        Customer customer = customerRepository.findByUserId(user.getId())
                .orElseThrow(() -> new UnauthorizedException("Customer profile not found"));
        
        // Delete existing API key if exists
        sdkApiKeyRepository.findByCustomerId(customer.getId())
                .ifPresent(sdkApiKeyRepository::delete);
        
        // Generate new API key
        String apiKey = apiKeyGenerator.generateApiKey();
        SdkApiKey sdkApiKey = SdkApiKey.builder()
                .customer(customer)
                .apiKey(apiKey)
                .expiresAt(LocalDateTime.now().plusYears(1)) // 1 year expiration
                .build();
        sdkApiKeyRepository.save(sdkApiKey);
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return SdkAuthResponse.success(apiKey, token, customer.getName(), customer.getPhone(),
                jwtUtil.getExpirationInSeconds());
    }
}
