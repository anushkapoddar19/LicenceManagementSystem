package org.lms.repository;

import org.lms.entity.SubscriptionPack;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionPackRepository extends JpaRepository<SubscriptionPack, Long> {
    Optional<SubscriptionPack> findBySku(String sku);
    boolean existsBySku(String sku);
    
    @Query("SELECT sp FROM SubscriptionPack sp WHERE sp.deletedAt IS NULL")
    Page<SubscriptionPack> findAllActive(Pageable pageable);
}
