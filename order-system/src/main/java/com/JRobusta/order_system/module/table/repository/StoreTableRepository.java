package com.JRobusta.order_system.module.table.repository;

import com.JRobusta.order_system.common.enums.TableStatus;
import com.JRobusta.order_system.module.table.entity.StoreTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StoreTableRepository extends JpaRepository<StoreTable, String> {
    List<StoreTable> findByStoreId(String storeId);
    List<StoreTable> findByStoreIdAndStatus(String storeId, TableStatus status);
    Optional<StoreTable> findByStoreIdAndCode(String storeId, String code);
}

