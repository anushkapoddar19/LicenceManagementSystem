package org.lms.repository;

import org.lms.entity.SdkApiKey;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SdkApiKeyRepository extends JpaRepository<SdkApiKey, Long> {
    
    @EntityGraph(attributePaths = {"customer", "customer.user"})
    @Query("SELECT sak FROM SdkApiKey sak WHERE sak.apiKey = :apiKey")
    Optional<SdkApiKey> findByApiKey(@Param("apiKey") String apiKey);
    
    Optional<SdkApiKey> findByCustomerId(Long customerId);
    void deleteByCustomerId(Long customerId);
}
