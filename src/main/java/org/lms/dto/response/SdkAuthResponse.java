package org.lms.dto.response;

public record SdkAuthResponse(
    Boolean success,
    String apiKey,
    String token,
    String name,
    String phone,
    Integer expiresIn
) {
    public static SdkAuthResponse success(String apiKey, String token, String name, String phone, Integer expiresIn) {
        return new SdkAuthResponse(true, apiKey, token, name, phone, expiresIn);
    }
}
