package org.lms.service;

import org.lms.dto.request.AssignSubscriptionRequest;
import org.lms.dto.request.SubscriptionRequest;
import org.lms.dto.response.CustomerSubscriptionResponse;
import org.lms.dto.response.DeactivateResponse;
import org.lms.dto.response.SubscriptionCreateResponse;
import org.lms.dto.response.SubscriptionDto;
import org.lms.dto.response.SubscriptionHistoryResponse;
import org.lms.entity.Customer;
import org.lms.entity.Subscription;
import org.lms.entity.Subscription.SubscriptionStatus;
import org.lms.entity.SubscriptionPack;
import org.lms.exception.BadRequestException;
import org.lms.exception.ResourceNotFoundException;
import org.lms.repository.CustomerRepository;
import org.lms.repository.SubscriptionPackRepository;
import org.lms.repository.SubscriptionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubscriptionService {
    
    private final SubscriptionRepository subscriptionRepository;
    private final CustomerRepository customerRepository;
    private final SubscriptionPackRepository subscriptionPackRepository;
    
    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                              CustomerRepository customerRepository,
                              SubscriptionPackRepository subscriptionPackRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.customerRepository = customerRepository;
        this.subscriptionPackRepository = subscriptionPackRepository;
    }
    
    public Page<SubscriptionDto> getAllSubscriptions(SubscriptionStatus status, Pageable pageable) {
        Page<Subscription> subscriptions = subscriptionRepository.findAllWithStatus(status, pageable);
        return subscriptions.map(this::toDto);
    }
    
    public CustomerSubscriptionResponse getCustomerSubscription(Long customerId) {
        Subscription subscription = subscriptionRepository.findActiveSubscriptionByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("No active subscription found"));
        
        return CustomerSubscriptionResponse.success(
                new CustomerSubscriptionResponse.SubscriptionDetails(
                        subscription.getId(),
                        new CustomerSubscriptionResponse.PackDetails(
                                subscription.getPack().getName(),
                                subscription.getPack().getSku(),
                                subscription.getPack().getPrice(),
                                subscription.getPack().getValidityMonths()
                        ),
                        subscription.getStatus().name().toLowerCase(),
                        subscription.getAssignedAt(),
                        subscription.getExpiresAt(),
                        subscription.isValid()
                )
        );
    }
    
    @Transactional
    public SubscriptionCreateResponse requestSubscription(Long customerId, SubscriptionRequest request) {
        Customer customer = customerRepository.findById(customerId)
                .filter(c -> !c.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        
        // Check if customer has active subscription
        subscriptionRepository.findActiveSubscriptionByCustomerId(customerId)
                .ifPresent(s -> {
                    throw new BadRequestException("Customer already has an active subscription");
                });
        
        SubscriptionPack pack = subscriptionPackRepository.findBySku(request.sku())
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Subscription pack with SKU: " + request.sku()));
        
        Subscription subscription = Subscription.builder()
                .customer(customer)
                .pack(pack)
                .status(SubscriptionStatus.REQUESTED)
                .build();
        
        subscription = subscriptionRepository.save(subscription);
        
        return SubscriptionCreateResponse.success(
                new SubscriptionCreateResponse.SubscriptionInfo(
                        subscription.getId(),
                        subscription.getStatus().name().toLowerCase(),
                        subscription.getRequestedAt()
                )
        );
    }
    
    @Transactional
    public void approveSubscription(Long subscriptionId) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription", subscriptionId));
        
        if (subscription.getStatus() != SubscriptionStatus.REQUESTED) {
            throw new BadRequestException("Only requested subscriptions can be approved");
        }
        
        subscription.setStatus(SubscriptionStatus.APPROVED);
        subscription.setApprovedAt(LocalDateTime.now());
        subscriptionRepository.save(subscription);
    }
    
    @Transactional
    public void assignSubscription(Long customerId, AssignSubscriptionRequest request) {
        Customer customer = customerRepository.findById(customerId)
                .filter(c -> !c.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", customerId));
        
        SubscriptionPack pack = subscriptionPackRepository.findById(request.packId())
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Subscription pack", request.packId()));
        
        // Check if customer has active subscription
        subscriptionRepository.findActiveSubscriptionByCustomerId(customerId)
                .ifPresent(s -> {
                    throw new BadRequestException("Customer already has an active subscription");
                });
        
        Subscription subscription = Subscription.builder()
                .customer(customer)
                .pack(pack)
                .status(SubscriptionStatus.ACTIVE)
                .approvedAt(LocalDateTime.now())
                .assignedAt(LocalDateTime.now())
                .expiresAt(LocalDateTime.now().plusMonths(pack.getValidityMonths()))
                .build();
        
        subscriptionRepository.save(subscription);
    }
    
    @Transactional
    public DeactivateResponse deactivateSubscription(Long customerId) {
        Subscription subscription = subscriptionRepository.findActiveSubscriptionByCustomerId(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("No active subscription found"));
        
        subscription.setStatus(SubscriptionStatus.INACTIVE);
        subscription.setDeactivatedAt(LocalDateTime.now());
        subscriptionRepository.save(subscription);
        
        return DeactivateResponse.success(subscription.getDeactivatedAt());
    }
    
    @Transactional
    public void unassignSubscription(Long customerId, Long subscriptionId) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription", subscriptionId));
        
        if (!subscription.getCustomer().getId().equals(customerId)) {
            throw new BadRequestException("Subscription does not belong to this customer");
        }
        
        subscription.setStatus(SubscriptionStatus.INACTIVE);
        subscription.setDeactivatedAt(LocalDateTime.now());
        subscriptionRepository.save(subscription);
    }
    
    public SubscriptionHistoryResponse getSubscriptionHistory(Long customerId, Pageable pageable) {
        Page<Subscription> subscriptions = subscriptionRepository
                .findByCustomerIdOrderByCreatedAtDesc(customerId, pageable);
        
        List<SubscriptionHistoryResponse.HistoryItem> history = subscriptions.getContent().stream()
                .map(s -> new SubscriptionHistoryResponse.HistoryItem(
                        s.getId(),
                        s.getPack().getName(),
                        s.getStatus().name().toLowerCase(),
                        s.getAssignedAt(),
                        s.getExpiresAt()
                ))
                .toList();
        
        SubscriptionHistoryResponse.Pagination pagination = new SubscriptionHistoryResponse.Pagination(
                subscriptions.getNumber() + 1,
                subscriptions.getSize(),
                (int) subscriptions.getTotalElements()
        );
        
        return SubscriptionHistoryResponse.success(history, pagination);
    }
    
    private SubscriptionDto toDto(Subscription subscription) {
        return new SubscriptionDto(
                subscription.getId(),
                subscription.getCustomer().getId(),
                subscription.getPack().getId(),
                subscription.getStatus().name().toLowerCase(),
                subscription.getPack().getName(),
                subscription.getPack().getSku(),
                subscription.getPack().getPrice(),
                subscription.getPack().getValidityMonths(),
                subscription.getRequestedAt(),
                subscription.getApprovedAt(),
                subscription.getAssignedAt(),
                subscription.getExpiresAt(),
                subscription.getDeactivatedAt(),
                subscription.getCreatedAt(),
                subscription.getUpdatedAt()
        );
    }
}
