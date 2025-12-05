package com.JRobusta.order_system.module.order.repository;

import com.JRobusta.order_system.module.order.entity.OrderItemSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderItemSnapshotRepository extends JpaRepository<OrderItemSnapshot, String> {
    Optional<OrderItemSnapshot> findByOrderItemId(String orderItemId);
    List<OrderItemSnapshot> findByOrderItemIdIn(List<String> orderItemIds);
}

