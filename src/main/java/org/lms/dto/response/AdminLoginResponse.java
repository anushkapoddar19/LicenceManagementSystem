package org.lms.dto.response;

public record AdminLoginResponse(
    Boolean success,
    String token,
    String email,
    Integer expiresIn
) {
    public static AdminLoginResponse success(String token, String email, Integer expiresIn) {
        return new AdminLoginResponse(true, token, email, expiresIn);
    }
}
