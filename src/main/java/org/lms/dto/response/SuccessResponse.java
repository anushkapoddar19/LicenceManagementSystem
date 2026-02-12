package org.lms.dto.response;

public record SuccessResponse(
    Boolean success,
    String message
) {
    public static SuccessResponse success(String message) {
        return new SuccessResponse(true, message);
    }
}
