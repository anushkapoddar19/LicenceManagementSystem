package org.lms.dto.response;

import java.time.LocalDateTime;

public record SubscriptionCreateResponse(
    Boolean success,
    String message,
    SubscriptionInfo subscription
) {
    public record SubscriptionInfo(
        Long id,
        String status,
        LocalDateTime requestedAt
    ) {}
    
    public static SubscriptionCreateResponse success(SubscriptionInfo subscription) {
        return new SubscriptionCreateResponse(true, "Subscription request submitted successfully", subscription);
    }
}
