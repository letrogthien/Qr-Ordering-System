package com.JRobusta.order_system.module.product.repository;

import com.JRobusta.order_system.module.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByStoreId(String storeId);
    List<Product> findByStoreIdAndAvailable(String storeId, Boolean available);
    List<Product> findByNameContainingIgnoreCase(String name);
}

