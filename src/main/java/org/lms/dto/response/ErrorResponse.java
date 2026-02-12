package org.lms.dto.response;

public record ErrorResponse(
    Boolean success,
    String message
) {
    public static ErrorResponse error(String message) {
        return new ErrorResponse(false, message);
    }
}
