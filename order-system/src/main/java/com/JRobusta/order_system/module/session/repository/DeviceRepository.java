package com.JRobusta.order_system.module.session.repository;

import com.JRobusta.order_system.module.session.entity.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device, String> {
    List<Device> findBySessionId(String sessionId);
    Optional<Device> findByDeviceFingerprint(String deviceFingerprint);
    Optional<Device> findByTokenHash(String tokenHash);
}

