package com.JRobusta.order_system.module.product.repository;

import com.JRobusta.order_system.module.product.entity.ProductVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductVariantRepository extends JpaRepository<ProductVariant, String> {
    List<ProductVariant> findByProductId(String productId);
    List<ProductVariant> findByProductIdAndAvailable(String productId, Boolean available);
    Optional<ProductVariant> findBySku(String sku);
}

