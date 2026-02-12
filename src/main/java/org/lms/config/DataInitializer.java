package org.lms.config;

import org.lms.entity.SubscriptionPack;
import org.lms.repository.SubscriptionPackRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    @Bean
    @Profile("!prod") // Only run in non-production environments
    public CommandLineRunner initSubscriptionPacks(SubscriptionPackRepository subscriptionPackRepository) {
        return args -> {
            // Check if data already exists
            if (subscriptionPackRepository.count() > 0) {
                logger.info("Subscription packs already exist. Skipping data initialization.");
                return;
            }
            
            logger.info("Initializing subscription packs data...");
            
            List<SubscriptionPack> packs = List.of(
                    SubscriptionPack.builder()
                            .name("Basic Plan")
                            .description("Perfect for individuals getting started. Includes essential features and basic support.")
                            .sku("basic-plan")
                            .price(new BigDecimal("9.99"))
                            .validityMonths(1)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Standard Plan")
                            .description("Ideal for small teams. Includes all basic features plus advanced tools and priority support.")
                            .sku("standard-plan")
                            .price(new BigDecimal("19.99"))
                            .validityMonths(1)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Premium Plan")
                            .description("Best for growing businesses. Full access to all features, advanced analytics, and 24/7 support.")
                            .sku("premium-plan")
                            .price(new BigDecimal("29.99"))
                            .validityMonths(1)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Enterprise Plan")
                            .description("For large organizations. Custom solutions, dedicated support, and enterprise-grade security.")
                            .sku("enterprise-plan")
                            .price(new BigDecimal("99.99"))
                            .validityMonths(1)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Basic Plan - Annual")
                            .description("Basic plan with 12 months validity. Save 20% compared to monthly billing.")
                            .sku("basic-plan-annual")
                            .price(new BigDecimal("95.90"))
                            .validityMonths(12)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Standard Plan - Annual")
                            .description("Standard plan with 12 months validity. Save 20% compared to monthly billing.")
                            .sku("standard-plan-annual")
                            .price(new BigDecimal("191.90"))
                            .validityMonths(12)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Premium Plan - Annual")
                            .description("Premium plan with 12 months validity. Save 20% compared to monthly billing.")
                            .sku("premium-plan-annual")
                            .price(new BigDecimal("287.90"))
                            .validityMonths(12)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Enterprise Plan - Annual")
                            .description("Enterprise plan with 12 months validity. Save 20% compared to monthly billing.")
                            .sku("enterprise-plan-annual")
                            .price(new BigDecimal("959.90"))
                            .validityMonths(12)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Starter Pack")
                            .description("Entry-level subscription for new users. 3 months validity with basic features.")
                            .sku("starter-pack")
                            .price(new BigDecimal("24.99"))
                            .validityMonths(3)
                            .build(),
                    
                    SubscriptionPack.builder()
                            .name("Professional Pack")
                            .description("For professionals who need advanced features. 6 months validity.")
                            .sku("professional-pack")
                            .price(new BigDecimal("119.94"))
                            .validityMonths(6)
                            .build()
            );
            
            subscriptionPackRepository.saveAll(packs);
            logger.info("Successfully initialized {} subscription packs", packs.size());
        };
    }
}
