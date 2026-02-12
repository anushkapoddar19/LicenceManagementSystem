package org.lms.dto.response;

public record CustomerSignupResponse(
    Boolean success,
    String message,
    String token,
    String name,
    String phone,
    Integer expiresIn
) {
    public static CustomerSignupResponse success(String token, String name, String phone, Integer expiresIn) {
        return new CustomerSignupResponse(true, "Account created successfully", token, name, phone, expiresIn);
    }
}
