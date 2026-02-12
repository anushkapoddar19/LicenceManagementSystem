package org.lms.dto.response;

import java.util.List;

public record SubscriptionPacksListResponse(
    Boolean success,
    List<SubscriptionPackDto> packs,
    Pagination pagination
) {
    public record Pagination(
        Integer page,
        Integer limit,
        Integer total
    ) {}
    
    public static SubscriptionPacksListResponse success(List<SubscriptionPackDto> packs, Pagination pagination) {
        return new SubscriptionPacksListResponse(true, packs, pagination);
    }
}
