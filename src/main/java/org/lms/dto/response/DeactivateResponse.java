package org.lms.dto.response;

import java.time.LocalDateTime;

public record DeactivateResponse(
    Boolean success,
    String message,
    LocalDateTime deactivatedAt
) {
    public static DeactivateResponse success(LocalDateTime deactivatedAt) {
        return new DeactivateResponse(true, "Subscription deactivated successfully", deactivatedAt);
    }
}
