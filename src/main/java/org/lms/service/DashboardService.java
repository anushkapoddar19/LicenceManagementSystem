package org.lms.service;

import org.lms.dto.response.DashboardResponse;
import org.lms.entity.Subscription.SubscriptionStatus;
import org.lms.repository.CustomerRepository;
import org.lms.repository.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    
    private final CustomerRepository customerRepository;
    private final SubscriptionRepository subscriptionRepository;
    
    public DashboardService(CustomerRepository customerRepository,
                           SubscriptionRepository subscriptionRepository) {
        this.customerRepository = customerRepository;
        this.subscriptionRepository = subscriptionRepository;
    }
    
    public DashboardResponse getDashboardData() {
        long totalCustomers = customerRepository.findAllActive(
                org.springframework.data.domain.PageRequest.of(0, 1)).getTotalElements();
        long activeSubscriptions = subscriptionRepository.countByStatus(SubscriptionStatus.ACTIVE);
        long pendingRequests = subscriptionRepository.countByStatus(SubscriptionStatus.REQUESTED);
        
        // Calculate total revenue from active subscriptions
        // This is a simplified calculation - in production, you'd want to sum actual payments
        BigDecimal totalRevenue = BigDecimal.ZERO; // Placeholder - implement based on actual payment records
        
        // Get recent activities (last 10 approved/assigned subscriptions)
        List<DashboardResponse.RecentActivity> recentActivities = subscriptionRepository
                .findAllWithStatus(null, org.springframework.data.domain.PageRequest.of(0, 10))
                .getContent().stream()
                .filter(s -> s.getApprovedAt() != null || s.getAssignedAt() != null)
                .map(s -> new DashboardResponse.RecentActivity(
                        s.getStatus() == SubscriptionStatus.APPROVED ? "subscription_approved" : "subscription_assigned",
                        s.getCustomer().getName(),
                        s.getPack().getName(),
                        s.getApprovedAt() != null ? s.getApprovedAt() : s.getAssignedAt()
                ))
                .limit(10)
                .collect(Collectors.toList());
        
        DashboardResponse.DashboardData data = new DashboardResponse.DashboardData(
                (int) totalCustomers,
                (int) activeSubscriptions,
                (int) pendingRequests,
                totalRevenue,
                recentActivities
        );
        
        return DashboardResponse.success(data);
    }
}
