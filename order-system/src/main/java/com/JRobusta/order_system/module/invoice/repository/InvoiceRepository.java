package com.JRobusta.order_system.module.invoice.repository;

import com.JRobusta.order_system.module.invoice.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, String> {
    Optional<Invoice> findByOrderId(String orderId);
    List<Invoice> findByStoreId(String storeId);
    Optional<Invoice> findByInvoiceNumber(String invoiceNumber);
}

