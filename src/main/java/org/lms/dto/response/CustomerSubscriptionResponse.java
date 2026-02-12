package org.lms.dto.response;

import java.time.LocalDateTime;

public record CustomerSubscriptionResponse(
    Boolean success,
    SubscriptionDetails subscription
) {
    public record SubscriptionDetails(
        Long id,
        PackDetails pack,
        String status,
        LocalDateTime assignedAt,
        LocalDateTime expiresAt,
        Boolean isValid
    ) {}
    
    public record PackDetails(
        String name,
        String sku,
        java.math.BigDecimal price,
        Integer validityMonths
    ) {}
    
    public static CustomerSubscriptionResponse success(SubscriptionDetails subscription) {
        return new CustomerSubscriptionResponse(true, subscription);
    }
}
