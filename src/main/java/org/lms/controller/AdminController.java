package org.lms.controller;

import jakarta.validation.Valid;
import org.lms.dto.request.AssignSubscriptionRequest;
import org.lms.dto.request.CustomerCreateRequest;
import org.lms.dto.request.CustomerUpdateRequest;
import org.lms.dto.request.SubscriptionPackCreateRequest;
import org.lms.dto.request.SubscriptionPackUpdateRequest;
import org.lms.dto.response.*;
import org.lms.entity.Subscription.SubscriptionStatus;
import org.springframework.data.domain.Page;
import org.lms.service.CustomerService;
import org.lms.service.DashboardService;
import org.lms.service.SubscriptionPackService;
import org.lms.service.SubscriptionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {
    
    private final DashboardService dashboardService;
    private final CustomerService customerService;
    private final SubscriptionPackService subscriptionPackService;
    private final SubscriptionService subscriptionService;
    
    public AdminController(DashboardService dashboardService,
                          CustomerService customerService,
                          SubscriptionPackService subscriptionPackService,
                          SubscriptionService subscriptionService) {
        this.dashboardService = dashboardService;
        this.customerService = customerService;
        this.subscriptionPackService = subscriptionPackService;
        this.subscriptionService = subscriptionService;
    }
    
    @GetMapping("/dashboard")
    public ResponseEntity<DashboardResponse> getDashboard() {
        return ResponseEntity.ok(dashboardService.getDashboardData());
    }
    
    // Customer Management
    @GetMapping("/customers")
    public ResponseEntity<CustomersListResponse> getCustomers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) String search) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<CustomerDto> customers = customerService.getAllCustomers(search, pageable);
        CustomersListResponse.Pagination pagination = new CustomersListResponse.Pagination(
                customers.getNumber() + 1,
                customers.getSize(),
                (int) customers.getTotalElements()
        );
        return ResponseEntity.ok(CustomersListResponse.success(customers.getContent(), pagination));
    }
    
    @GetMapping("/customers/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(CustomerResponse.success(customerService.getCustomerById(customerId)));
    }
    
    @PostMapping("/customers")
    public ResponseEntity<CustomerResponse> createCustomer(@Valid @RequestBody CustomerCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(CustomerResponse.success(customerService.createCustomer(request)));
    }
    
    @PutMapping("/customers/{customerId}")
    public ResponseEntity<CustomerResponse> updateCustomer(
            @PathVariable Long customerId,
            @Valid @RequestBody CustomerUpdateRequest request) {
        return ResponseEntity.ok(CustomerResponse.success(customerService.updateCustomer(customerId, request)));
    }
    
    @DeleteMapping("/customers/{customerId}")
    public ResponseEntity<SuccessResponse> deleteCustomer(@PathVariable Long customerId) {
        customerService.deleteCustomer(customerId);
        return ResponseEntity.ok(SuccessResponse.success("Customer deleted successfully"));
    }
    
    // Subscription Pack Management
    @GetMapping("/subscription-packs")
    public ResponseEntity<SubscriptionPacksListResponse> getSubscriptionPacks(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<SubscriptionPackDto> packs = subscriptionPackService.getAllPacks(pageable);
        SubscriptionPacksListResponse.Pagination pagination = new SubscriptionPacksListResponse.Pagination(
                packs.getNumber() + 1,
                packs.getSize(),
                (int) packs.getTotalElements()
        );
        return ResponseEntity.ok(SubscriptionPacksListResponse.success(packs.getContent(), pagination));
    }
    
    @PostMapping("/subscription-packs")
    public ResponseEntity<SubscriptionPackResponse> createSubscriptionPack(
            @Valid @RequestBody SubscriptionPackCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(SubscriptionPackResponse.success(subscriptionPackService.createPack(request)));
    }
    
    @PutMapping("/subscription-packs/{packId}")
    public ResponseEntity<SubscriptionPackResponse> updateSubscriptionPack(
            @PathVariable Long packId,
            @Valid @RequestBody SubscriptionPackUpdateRequest request) {
        return ResponseEntity.ok(SubscriptionPackResponse.success(subscriptionPackService.updatePack(packId, request)));
    }
    
    @DeleteMapping("/subscription-packs/{packId}")
    public ResponseEntity<SuccessResponse> deleteSubscriptionPack(@PathVariable Long packId) {
        subscriptionPackService.deletePack(packId);
        return ResponseEntity.ok(SuccessResponse.success("Subscription pack deleted successfully"));
    }
    
    // Subscription Management
    @GetMapping("/subscriptions")
    public ResponseEntity<SubscriptionsListResponse> getSubscriptions(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit,
            @RequestParam(required = false) SubscriptionStatus status) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<SubscriptionDto> subscriptions = subscriptionService.getAllSubscriptions(status, pageable);
        SubscriptionsListResponse.Pagination pagination = new SubscriptionsListResponse.Pagination(
                subscriptions.getNumber() + 1,
                subscriptions.getSize(),
                (int) subscriptions.getTotalElements()
        );
        return ResponseEntity.ok(SubscriptionsListResponse.success(subscriptions.getContent(), pagination));
    }
    
    @PostMapping("/subscriptions/{subscriptionId}/approve")
    public ResponseEntity<SuccessResponse> approveSubscription(@PathVariable Long subscriptionId) {
        subscriptionService.approveSubscription(subscriptionId);
        return ResponseEntity.ok(SuccessResponse.success("Subscription approved successfully"));
    }
    
    @PostMapping("/customers/{customerId}/assign-subscription")
    public ResponseEntity<SuccessResponse> assignSubscription(
            @PathVariable Long customerId,
            @Valid @RequestBody AssignSubscriptionRequest request) {
        subscriptionService.assignSubscription(customerId, request);
        return ResponseEntity.ok(SuccessResponse.success("Subscription assigned successfully"));
    }
    
    @DeleteMapping("/customers/{customerId}/subscription/{subscriptionId}")
    public ResponseEntity<SuccessResponse> unassignSubscription(
            @PathVariable Long customerId,
            @PathVariable Long subscriptionId) {
        subscriptionService.unassignSubscription(customerId, subscriptionId);
        return ResponseEntity.ok(SuccessResponse.success("Subscription unassigned successfully"));
    }
}
