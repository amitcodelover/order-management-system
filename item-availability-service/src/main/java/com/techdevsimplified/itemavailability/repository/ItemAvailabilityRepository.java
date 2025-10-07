package com.techdevsimplified.itemavailability.repository;

import com.techdevsimplified.itemavailability.model.ItemAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemAvailabilityRepository extends JpaRepository<ItemAvailability, Long> {
    boolean existsBySkuCodeAndQuantityIsGreaterThanEqual(String skuCode, Integer quantity);
}
