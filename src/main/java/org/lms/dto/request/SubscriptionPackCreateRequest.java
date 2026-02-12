package org.lms.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record SubscriptionPackCreateRequest(
    @NotBlank(message = "Name is required")
    String name,
    
    @NotBlank(message = "Description is required")
    String description,
    
    @NotBlank(message = "SKU is required")
    String sku,
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    BigDecimal price,
    
    @NotNull(message = "Validity months is required")
    @Min(value = 1, message = "Validity months must be at least 1")
    @Max(value = 12, message = "Validity months must be at most 12")
    Integer validityMonths
) {}
