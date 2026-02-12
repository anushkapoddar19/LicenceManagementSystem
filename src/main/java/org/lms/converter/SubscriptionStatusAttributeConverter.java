package org.lms.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.lms.entity.Subscription;

@Converter(autoApply = true)
public class SubscriptionStatusAttributeConverter implements AttributeConverter<Subscription.SubscriptionStatus, String> {
    
    @Override
    public String convertToDatabaseColumn(Subscription.SubscriptionStatus status) {
        if (status == null) {
            return null;
        }
        return status.name(); // Store as uppercase
    }
    
    @Override
    public Subscription.SubscriptionStatus convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.trim().isEmpty()) {
            return Subscription.SubscriptionStatus.REQUESTED; // Default status
        }
        try {
            // Try case-sensitive first (normal case)
            return Subscription.SubscriptionStatus.valueOf(dbData);
        } catch (IllegalArgumentException e) {
            // If that fails, try uppercase (handle lowercase database values)
            try {
                return Subscription.SubscriptionStatus.valueOf(dbData.toUpperCase());
            } catch (IllegalArgumentException ex) {
                // If still fails, return default
                return Subscription.SubscriptionStatus.REQUESTED;
            }
        }
    }
}
