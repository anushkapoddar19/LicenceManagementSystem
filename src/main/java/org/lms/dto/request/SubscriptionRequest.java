package org.lms.dto.request;

import jakarta.validation.constraints.NotBlank;

public record SubscriptionRequest(
    @NotBlank(message = "SKU is required")
    String sku
) {}
