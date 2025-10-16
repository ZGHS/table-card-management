package com.esmart.table.service.impl;

import com.esmart.table.model.BaseStationDO;
import com.esmart.table.repository.BaseStationRepository;
import com.esmart.table.service.BaseStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class BaseStationServiceImpl implements BaseStationService {
    
    @Autowired
    private BaseStationRepository baseStationRepository;
    
    @Override
    public List<BaseStationDO> findAll() {
        return baseStationRepository.findAll();
    }
    
    @Override
    public Optional<BaseStationDO> findById(Long id) {
        return baseStationRepository.findById(id);
    }
    
    @Override
    @Transactional
    public BaseStationDO save(BaseStationDO baseStationDO) {
        return baseStationRepository.save(baseStationDO);
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        baseStationRepository.deleteById(id);
    }
    
    @Override
    public Optional<BaseStationDO> findByStationCode(String stationCode) {
        return baseStationRepository.findByStationCode(stationCode);
    }
    
    @Override
    public Optional<BaseStationDO> findByIpAddress(String ipAddress) {
        return baseStationRepository.findByIpAddress(ipAddress);
    }
}
