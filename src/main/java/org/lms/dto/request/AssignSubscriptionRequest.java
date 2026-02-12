package org.lms.dto.request;

import jakarta.validation.constraints.NotNull;

public record AssignSubscriptionRequest(
    @NotNull(message = "Pack ID is required")
    Long packId
) {}
