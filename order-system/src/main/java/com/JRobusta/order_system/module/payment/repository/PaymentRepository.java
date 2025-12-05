package com.JRobusta.order_system.module.payment.repository;

import com.JRobusta.order_system.common.enums.PaymentMethod;
import com.JRobusta.order_system.common.enums.PaymentStatus;
import com.JRobusta.order_system.module.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    List<Payment> findByOrderId(String orderId);
    List<Payment> findByStoreId(String storeId);
    List<Payment> findByStatus(PaymentStatus status);
    List<Payment> findByMethod(PaymentMethod method);
    Optional<Payment> findByOrderIdAndStatus(String orderId, PaymentStatus status);
}

