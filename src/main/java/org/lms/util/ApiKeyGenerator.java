package org.lms.util;

import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.Base64;

@Component
public class ApiKeyGenerator {
    
    private static final String PREFIX = "sk-sdk-";
    private static final int KEY_LENGTH = 32;
    private final SecureRandom secureRandom;
    
    public ApiKeyGenerator() {
        this.secureRandom = new SecureRandom();
    }
    
    public String generateApiKey() {
        byte[] randomBytes = new byte[KEY_LENGTH];
        secureRandom.nextBytes(randomBytes);
        String encoded = Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
        return PREFIX + encoded;
    }
}
