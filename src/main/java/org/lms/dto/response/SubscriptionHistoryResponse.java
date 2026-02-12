package org.lms.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record SubscriptionHistoryResponse(
    Boolean success,
    List<HistoryItem> history,
    Pagination pagination
) {
    public record HistoryItem(
        Long id,
        String packName,
        String status,
        LocalDateTime assignedAt,
        LocalDateTime expiresAt
    ) {}
    
    public record Pagination(
        Integer page,
        Integer limit,
        Integer total
    ) {}
    
    public static SubscriptionHistoryResponse success(List<HistoryItem> history, Pagination pagination) {
        return new SubscriptionHistoryResponse(true, history, pagination);
    }
}
