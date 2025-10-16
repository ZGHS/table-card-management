package com.esmart.table.repository;

import com.esmart.table.model.BaseStationDO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BaseStationRepository extends JpaRepository<BaseStationDO, Long> {
    // 自动生成基础CRUD方法
    Optional<BaseStationDO> findByStationCode(String stationCode);
    Optional<BaseStationDO> findByIpAddress(String ipAddress);
}
