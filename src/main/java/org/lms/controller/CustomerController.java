package org.lms.controller;

import jakarta.validation.Valid;
import org.lms.dto.request.SubscriptionRequest;
import org.lms.dto.response.CustomerSubscriptionResponse;
import org.lms.dto.response.DeactivateResponse;
import org.lms.dto.response.SubscriptionCreateResponse;
import org.lms.dto.response.SubscriptionHistoryResponse;
import org.lms.repository.CustomerRepository;
import org.lms.repository.UserRepository;
import org.lms.service.SubscriptionService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {
    
    private final SubscriptionService subscriptionService;
    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    
    public CustomerController(SubscriptionService subscriptionService,
                             UserRepository userRepository,
                             CustomerRepository customerRepository) {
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
    
    @GetMapping("/subscription")
    public ResponseEntity<CustomerSubscriptionResponse> getCurrentSubscription(Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        return ResponseEntity.ok(subscriptionService.getCustomerSubscription(customerId));
    }
    
    @PostMapping("/subscription")
    public ResponseEntity<SubscriptionCreateResponse> requestSubscription(
            @Valid @RequestBody SubscriptionRequest request,
            Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subscriptionService.requestSubscription(customerId, request));
    }
    
    @DeleteMapping("/subscription")
    public ResponseEntity<DeactivateResponse> deactivateSubscription(Authentication authentication) {
        Long customerId = getCurrentCustomerId(authentication);
        return ResponseEntity.ok(subscriptionService.deactivateSubscription(customerId));
    }
    
    @GetMapping("/subscription-history")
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
