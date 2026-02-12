package org.lms.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.lms.entity.User;

@Converter(autoApply = true)
public class RoleAttributeConverter implements AttributeConverter<User.Role, String> {
    
    @Override
    public String convertToDatabaseColumn(User.Role role) {
        if (role == null) {
            return null;
        }
        return role.name(); // Store as uppercase
    }
    
    @Override
    public User.Role convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.trim().isEmpty()) {
            return User.Role.CUSTOMER; // Default role
        }
        try {
            // Try case-sensitive first (normal case)
            return User.Role.valueOf(dbData);
        } catch (IllegalArgumentException e) {
            // If that fails, try uppercase (handle lowercase database values)
            try {
                return User.Role.valueOf(dbData.toUpperCase());
            } catch (IllegalArgumentException ex) {
                // If still fails, return default
                return User.Role.CUSTOMER;
            }
        }
    }
}
