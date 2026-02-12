package org.lms.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record DashboardResponse(
    Boolean success,
    DashboardData data
) {
    public record DashboardData(
        Integer totalCustomers,
        Integer activeSubscriptions,
        Integer pendingRequests,
        java.math.BigDecimal totalRevenue,
        List<RecentActivity> recentActivities
    ) {}
    
    public record RecentActivity(
        String type,
        String customer,
        String pack,
        LocalDateTime timestamp
    ) {}
    
    public static DashboardResponse success(DashboardData data) {
        return new DashboardResponse(true, data);
    }
}
