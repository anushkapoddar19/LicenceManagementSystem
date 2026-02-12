package org.lms.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.lms.entity.SdkApiKey;
import org.lms.repository.SdkApiKeyRepository;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class ApiKeyAuthenticationFilter extends OncePerRequestFilter {
    
    private final SdkApiKeyRepository sdkApiKeyRepository;
    
    public ApiKeyAuthenticationFilter(SdkApiKeyRepository sdkApiKeyRepository) {
        this.sdkApiKeyRepository = sdkApiKeyRepository;
    }
    
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        
        // Only process SDK endpoints
        String path = request.getRequestURI();
        if (!path.startsWith("/sdk/v1/")) {
            filterChain.doFilter(request, response);
            return;
        }
        
        String apiKey = request.getHeader("X-API-Key");
        
        if (apiKey != null && !apiKey.isEmpty()) {
            sdkApiKeyRepository.findByApiKey(apiKey)
                    .filter(SdkApiKey::isValid)
                    .ifPresent(sdkApiKey -> {
                        try {
                            // Eagerly fetch the customer and user to avoid lazy loading issues
                            String email = sdkApiKey.getCustomer().getUser().getEmail();
                            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                                    email,
                                    null,
                                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_CUSTOMER"))
                            );
                            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                            SecurityContextHolder.getContext().setAuthentication(authentication);
                        } catch (Exception e) {
                            // Log error but continue filter chain
                            // Authentication will fail if email cannot be retrieved
                        }
                    });
        }
        
        filterChain.doFilter(request, response);
    }
}
