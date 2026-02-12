package org.lms.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

public record SdkSubscriptionResponse(
    Boolean success,
    SdkSubscriptionDetails subscription
) {
    public record SdkSubscriptionDetails(
        Long id,
        @JsonProperty("pack_name") String packName,
        @JsonProperty("pack_sku") String packSku,
        java.math.BigDecimal price,
        String status,
        @JsonProperty("assigned_at") LocalDateTime assignedAt,
        @JsonProperty("expires_at") LocalDateTime expiresAt,
        @JsonProperty("is_valid") Boolean isValid
    ) {}
    
    public static SdkSubscriptionResponse success(SdkSubscriptionDetails subscription) {
        return new SdkSubscriptionResponse(true, subscription);
    }
}
