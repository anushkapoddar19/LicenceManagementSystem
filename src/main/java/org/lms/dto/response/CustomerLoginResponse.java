package org.lms.dto.response;

public record CustomerLoginResponse(
    Boolean success,
    String token,
    String name,
    String phone,
    Integer expiresIn
) {
    public static CustomerLoginResponse success(String token, String name, String phone, Integer expiresIn) {
        return new CustomerLoginResponse(true, token, name, phone, expiresIn);
    }
}
