package com.JRobusta.order_system.module.order.repository;

import com.JRobusta.order_system.common.enums.OrderStatus;
import com.JRobusta.order_system.module.order.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, String> {
    List<Order> findBySessionId(String sessionId);
    List<Order> findByStoreId(String storeId);
    List<Order> findByTableId(String tableId);
    List<Order> findByStatus(OrderStatus status);
    List<Order> findByStoreIdAndStatus(String storeId, OrderStatus status);
    List<Order> findBySessionIdAndStatus(String sessionId, OrderStatus status);
}

