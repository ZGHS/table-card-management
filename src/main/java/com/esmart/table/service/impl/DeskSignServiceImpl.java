package com.esmart.table.service.impl;

import com.esmart.table.model.DeskSignDO;
import com.esmart.table.repository.DeskSignRepository;
import com.esmart.table.service.DeskSignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class DeskSignServiceImpl implements DeskSignService {

    @Autowired
    private DeskSignRepository deskSignRepository;

    @Override
    public List<DeskSignDO> findAll() {
        return deskSignRepository.findAll();
    }

    @Override
    public Optional<DeskSignDO> findById(Long id) {
        return deskSignRepository.findById(id);
    }

    @Override
    public DeskSignDO save(DeskSignDO deskSignDO) {
        if (deskSignDO.getId() == null) {
            deskSignDO.setCreateTime(LocalDateTime.now());
        }
        deskSignDO.setUpdateTime(LocalDateTime.now());
        return deskSignRepository.save(deskSignDO);
    }

    @Override
    public void deleteById(Long id) {
        deskSignRepository.deleteById(id);
    }

    @Override
    public Optional<DeskSignDO> findBySignCode(String signCode) {
        return deskSignRepository.findBySignCode(signCode);
    }

    @Override
    public List<DeskSignDO> findByBaseStationId(Long baseStationId) {
        return deskSignRepository.findByBaseStationDOId(baseStationId);
    }

    @Override
    public List<DeskSignDO> findByStatus(Integer status) {
        return deskSignRepository.findByStatus(status);
    }

    @Override
    public DeskSignDO updateStatus(Long id, Integer status) {
        DeskSignDO deskSignDO = deskSignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("桌牌不存在: " + id));
        deskSignDO.setStatus(status);
        deskSignDO.setUpdateTime(LocalDateTime.now());
        return deskSignRepository.save(deskSignDO);
    }

    @Override
    public DeskSignDO updatePowerMode(Long id, Integer powerMode) {
        DeskSignDO deskSignDO = deskSignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("桌牌不存在: " + id));
        deskSignDO.setPowerMode(powerMode);
        deskSignDO.setUpdateTime(LocalDateTime.now());
        return deskSignRepository.save(deskSignDO);
    }

    @Override
    public DeskSignDO updateClearStatus(Long id, Integer clearStatus) {
        DeskSignDO deskSignDO = deskSignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("桌牌不存在: " + id));
        deskSignDO.setClearStatus(clearStatus);
        deskSignDO.setUpdateTime(LocalDateTime.now());
        if (clearStatus == 1) {
            deskSignDO.setLastContentTime(LocalDateTime.now());
        }
        return deskSignRepository.save(deskSignDO);
    }

    @Override
    public List<DeskSignDO> findActiveDeskSigns() {
        return deskSignRepository.findByIsDeletedFalse();
    }

    @Transactional
    @Override
    public List<DeskSignDO> batchUpdateStatus(List<Long> ids, Integer status) {
        List<DeskSignDO> deskSigns = deskSignRepository.findAllById(ids);
        LocalDateTime now = LocalDateTime.now();
        
        deskSigns.forEach(deskSign -> {
            deskSign.setStatus(status);
            deskSign.setUpdateTime(now);
        });
        
        return deskSignRepository.saveAll(deskSigns);
    }

    @Override
    public void softDelete(Long id) {
        DeskSignDO deskSignDO = deskSignRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("桌牌不存在: " + id));
        deskSignDO.setIsDeleted(true);
        deskSignDO.setUpdateTime(LocalDateTime.now());
        deskSignRepository.save(deskSignDO);
    }
}
