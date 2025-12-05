package com.JRobusta.order_system.module.store.repository;

import com.JRobusta.order_system.module.store.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import com.JRobusta.order_system.common.enums.StoreStatus;

@Repository
public interface StoreRepository extends JpaRepository<Store, String> {
    List<Store> findByStatus(StoreStatus status);
    List<Store> findByNameContainingIgnoreCase(String name);
}

