package org.lms.dto.response;

public record SubscriptionPackResponse(
    Boolean success,
    SubscriptionPackDto pack
) {
    public static SubscriptionPackResponse success(SubscriptionPackDto pack) {
        return new SubscriptionPackResponse(true, pack);
    }
}
