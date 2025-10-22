package com.example.salonmanagement.repository;

import com.example.salonmanagement.entity.ProductUsageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductUsageRepository extends JpaRepository<ProductUsageEntity, Long> {
}
