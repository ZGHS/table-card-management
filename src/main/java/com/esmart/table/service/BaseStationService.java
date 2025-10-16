package com.esmart.table.service;

import com.esmart.table.model.BaseStationDO;

import java.util.List;
import java.util.Optional;

public interface BaseStationService {
    List<BaseStationDO> findAll();
    Optional<BaseStationDO> findById(Long id);
    BaseStationDO save(BaseStationDO baseStationDO);
    void deleteById(Long id);
    Optional<BaseStationDO> findByStationCode(String stationCode);
    Optional<BaseStationDO> findByIpAddress(String ipAddress);
}
