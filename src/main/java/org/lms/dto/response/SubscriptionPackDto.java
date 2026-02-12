package org.lms.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SubscriptionPackDto(
    Long id,
    String name,
    String description,
    String sku,
    BigDecimal price,
    Integer validityMonths,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
