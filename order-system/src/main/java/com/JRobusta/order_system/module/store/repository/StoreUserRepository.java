package com.JRobusta.order_system.module.store.repository;

import com.JRobusta.order_system.module.store.entity.StoreUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoreUserRepository extends JpaRepository<StoreUser, String> {
    List<StoreUser> findByStoreId(String storeId);
    List<StoreUser> findByUserId(String userId);
    List<StoreUser> findByStoreIdAndActive(String storeId, Boolean active);
    Optional<StoreUser> findByStoreIdAndUserId(String storeId, String userId);
}

