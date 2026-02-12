package org.lms.controller;

import jakarta.validation.Valid;
import org.lms.dto.request.CustomerLoginRequest;
import org.lms.dto.request.SdkAuthRequest;
import org.lms.dto.request.SubscriptionRequest;
import org.lms.dto.response.*;
import org.lms.repository.CustomerRepository;
import org.lms.repository.UserRepository;
import org.lms.service.AuthService;
import org.lms.service.SubscriptionService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sdk")
public class SdkController {
    
    private final AuthService authService;
    private final SubscriptionService subscriptionService;
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    
    public SdkController(AuthService authService,
                        SubscriptionService subscriptionService,
                        UserRepository userRepository,
                        CustomerRepository customerRepository) {
        this.authService = authService;
        this.subscriptionService = subscriptionService;
        this.userRepository = userRepository;
        this.customerRepository = customerRepository;
    }
    
    private Long getCurrentCustomerId(Authentication authentication) {
        String email = authentication.getName();
        return customerRepository.findByUserEmail(email)
                .orElseThrow(() -> new RuntimeException("Customer not found"))
                .getId();
    }
    
    @PostMapping("/auth/login")
    public ResponseEntity<SdkAuthResponse> sdkLogin(@Valid @RequestBody CustomerLoginRequest request) {
        // Convert CustomerLoginRequest to SdkAuthRequest
        // Note: In production, you might want a separate SDK API key validation
        SdkAuthRequest sdkRequest = new SdkAuthRequest(
                request.email(),
                request.password(),
                "sdk-default-key" // This should be validated against a master SDK key
        );
        return ResponseEntity.ok(authService.sdkAuth(sdkRequest));
    }
    
    @GetMapping("/v1/subscription")
    public ResponseEntity<SdkSubscriptionResponse> getCurrentSubscription(Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        CustomerSubscriptionResponse response = subscriptionService.getCustomerSubscription(customerId);
        CustomerSubscriptionResponse.SubscriptionDetails details = response.subscription();
        
        SdkSubscriptionResponse.SdkSubscriptionDetails sdkDetails = new SdkSubscriptionResponse.SdkSubscriptionDetails(
                details.id(),
                details.pack().name(),
                details.pack().sku(),
                details.pack().price(),
                details.status(),
                details.assignedAt(),
                details.expiresAt(),
                details.isValid()
        );
        
        return ResponseEntity.ok(SdkSubscriptionResponse.success(sdkDetails));
    }
    
    @PostMapping("/v1/subscription")
    public ResponseEntity<SubscriptionCreateResponse> requestSubscription(
            @Valid @RequestBody SubscriptionRequestSdk request,
            Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        SubscriptionRequest subscriptionRequest = new SubscriptionRequest(request.packSku());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subscriptionService.requestSubscription(customerId, subscriptionRequest));
    }
    
    public record SubscriptionRequestSdk(
            @com.fasterxml.jackson.annotation.JsonProperty("pack_sku")
            @jakarta.validation.constraints.NotBlank(message = "pack_sku is required") 
            String packSku
    ) {}
    
    @DeleteMapping("/v1/subscription")
    public ResponseEntity<DeactivateResponse> deactivateSubscription(Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        return ResponseEntity.ok(subscriptionService.deactivateSubscription(customerId));
    }
    
    @GetMapping("/v1/subscription-history")
    public ResponseEntity<SubscriptionHistoryResponse> getSubscriptionHistory(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(defaultValue = "desc") String sort,
            Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        Sort.Direction direction = sort.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page - 1, limit, Sort.by(direction, "createdAt"));
        return ResponseEntity.ok(subscriptionService.getSubscriptionHistory(customerId, pageable));
    }
}
