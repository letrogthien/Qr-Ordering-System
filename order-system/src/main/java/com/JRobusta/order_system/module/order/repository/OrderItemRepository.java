package com.JRobusta.order_system.module.order.repository;

import com.JRobusta.order_system.common.enums.OrderItemStatus;
import com.JRobusta.order_system.module.order.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, String> {
    List<OrderItem> findByOrderId(String orderId);
    List<OrderItem> findByProductVariantId(String productVariantId);
    List<OrderItem> findByOrderIdAndStatus(String orderId, OrderItemStatus status);
}

