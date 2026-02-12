package org.lms.dto.response;

import java.util.List;

public record SubscriptionsListResponse(
    Boolean success,
    List<SubscriptionDto> subscriptions,
    Pagination pagination
) {
    public record Pagination(
        Integer page,
        Integer limit,
        Integer total
    ) {}
    
    public static SubscriptionsListResponse success(List<SubscriptionDto> subscriptions, Pagination pagination) {
        return new SubscriptionsListResponse(true, subscriptions, pagination);
    }
}
