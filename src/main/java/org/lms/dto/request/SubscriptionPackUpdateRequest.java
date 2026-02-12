package org.lms.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.math.BigDecimal;

public record SubscriptionPackUpdateRequest(
    String name,
    String description,
    String sku,
    @DecimalMin(value = "0.01", message = "Price must be greater than 0")
    BigDecimal price,
    @Min(value = 1, message = "Validity months must be at least 1")
    @Max(value = 12, message = "Validity months must be at most 12")
    Integer validityMonths
) {}
