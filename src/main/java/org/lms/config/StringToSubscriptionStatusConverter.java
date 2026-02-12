package org.lms.config;

import org.lms.entity.Subscription;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToSubscriptionStatusConverter implements Converter<String, Subscription.SubscriptionStatus> {
    
    @Override
    public Subscription.SubscriptionStatus convert(String source) {
        if (source == null || source.trim().isEmpty()) {
            return null;
        }
        try {
            // Try case-sensitive first (normal case)
            return Subscription.SubscriptionStatus.valueOf(source);
        } catch (IllegalArgumentException e) {
            // If that fails, try uppercase (handle lowercase query parameters)
            try {
                return Subscription.SubscriptionStatus.valueOf(source.toUpperCase());
            } catch (IllegalArgumentException ex) {
                // If still fails, throw a more descriptive exception
                throw new IllegalArgumentException(
                    "Invalid subscription status: " + source + 
                    ". Valid values are: REQUESTED, APPROVED, ACTIVE, INACTIVE, EXPIRED");
            }
        }
    }
}
