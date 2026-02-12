package org.lms.dto.response;

import java.time.LocalDateTime;

public record SubscriptionDto(
    Long id,
    Long customerId,
    Long packId,
    String status,
    String packName,
    String packSku,
    java.math.BigDecimal price,
    Integer validityMonths,
    LocalDateTime requestedAt,
    LocalDateTime approvedAt,
    LocalDateTime assignedAt,
    LocalDateTime expiresAt,
    LocalDateTime deactivatedAt,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
