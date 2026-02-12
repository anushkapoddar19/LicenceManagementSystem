package org.lms.dto.response;

import java.time.LocalDateTime;

public record CustomerDto(
    Long id,
    String name,
    String email,
    String phone,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
