package org.lms.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    private final StringToSubscriptionStatusConverter stringToSubscriptionStatusConverter;
    
    public WebConfig(StringToSubscriptionStatusConverter stringToSubscriptionStatusConverter) {
        this.stringToSubscriptionStatusConverter = stringToSubscriptionStatusConverter;
    }
    
    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(stringToSubscriptionStatusConverter);
    }
}
