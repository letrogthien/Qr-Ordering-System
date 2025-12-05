package com.JRobusta.order_system.module.session.repository;

import com.JRobusta.order_system.common.enums.SessionStatus;
import com.JRobusta.order_system.module.session.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SessionRepository extends JpaRepository<Session, String> {
    List<Session> findByStoreId(String storeId);
    List<Session> findByTableId(String tableId);
    List<Session> findByStatus(SessionStatus status);
    Optional<Session> findByTableIdAndStatus(String tableId, SessionStatus status);
    List<Session> findByStoreIdAndStatus(String storeId, SessionStatus status);
}

