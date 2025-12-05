package com.JRobusta.order_system.module.store.repository;

import com.JRobusta.order_system.common.enums.BankAccountStatus;
import com.JRobusta.order_system.module.store.entity.StoreBank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StoreBankRepository extends JpaRepository<StoreBank, String> {
    List<StoreBank> findByStoreId(String storeId);
    List<StoreBank> findByStatus(BankAccountStatus status);
    List<StoreBank> findByStoreIdAndStatus(String storeId, BankAccountStatus status);
}

