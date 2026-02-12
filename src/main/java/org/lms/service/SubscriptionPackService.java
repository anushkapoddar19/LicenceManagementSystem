package org.lms.service;

import org.lms.dto.request.SubscriptionPackCreateRequest;
import org.lms.dto.request.SubscriptionPackUpdateRequest;
import org.lms.dto.response.SubscriptionPackDto;
import org.lms.entity.SubscriptionPack;
import org.lms.exception.BadRequestException;
import org.lms.exception.ResourceNotFoundException;
import org.lms.repository.SubscriptionPackRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class SubscriptionPackService {
    
    private final SubscriptionPackRepository subscriptionPackRepository;
    
    public SubscriptionPackService(SubscriptionPackRepository subscriptionPackRepository) {
        this.subscriptionPackRepository = subscriptionPackRepository;
    }
    
    public Page<SubscriptionPackDto> getAllPacks(Pageable pageable) {
        return subscriptionPackRepository.findAllActive(pageable)
                .map(this::toDto);
    }
    
    public SubscriptionPackDto getPackById(Long id) {
        SubscriptionPack pack = subscriptionPackRepository.findById(id)
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Subscription pack", id));
        return toDto(pack);
    }
    
    public SubscriptionPackDto getPackBySku(String sku) {
        SubscriptionPack pack = subscriptionPackRepository.findBySku(sku)
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Subscription pack with SKU: " + sku));
        return toDto(pack);
    }
    
    @Transactional
    public SubscriptionPackDto createPack(SubscriptionPackCreateRequest request) {
        if (subscriptionPackRepository.existsBySku(request.sku())) {
            throw new BadRequestException("SKU already exists");
        }
        
        SubscriptionPack pack = SubscriptionPack.builder()
                .name(request.name())
                .description(request.description())
                .sku(request.sku())
                .price(request.price())
                .validityMonths(request.validityMonths())
                .build();
        
        pack = subscriptionPackRepository.save(pack);
        return toDto(pack);
    }
    
    @Transactional
    public SubscriptionPackDto updatePack(Long id, SubscriptionPackUpdateRequest request) {
        SubscriptionPack pack = subscriptionPackRepository.findById(id)
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Subscription pack", id));
        
        if (request.name() != null && !request.name().trim().isEmpty()) {
            pack.setName(request.name().trim());
        }
        if (request.description() != null) {
            pack.setDescription(request.description());
        }
        if (request.sku() != null && !request.sku().trim().isEmpty()) {
            if (!pack.getSku().equals(request.sku()) && subscriptionPackRepository.existsBySku(request.sku())) {
                throw new BadRequestException("SKU already exists");
            }
            pack.setSku(request.sku().trim());
        }
        if (request.price() != null) {
            pack.setPrice(request.price());
        }
        if (request.validityMonths() != null) {
            pack.setValidityMonths(request.validityMonths());
        }
        
        pack = subscriptionPackRepository.save(pack);
        return toDto(pack);
    }
    
    @Transactional
    public void deletePack(Long id) {
        SubscriptionPack pack = subscriptionPackRepository.findById(id)
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Subscription pack", id));
        
        pack.setDeletedAt(LocalDateTime.now());
        subscriptionPackRepository.save(pack);
    }
    
    private SubscriptionPackDto toDto(SubscriptionPack pack) {
        return new SubscriptionPackDto(
                pack.getId(),
                pack.getName(),
                pack.getDescription(),
                pack.getSku(),
                pack.getPrice(),
                pack.getValidityMonths(),
                pack.getCreatedAt(),
                pack.getUpdatedAt()
        );
    }
}
