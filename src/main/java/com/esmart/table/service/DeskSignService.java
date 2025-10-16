package com.esmart.table.service;

import com.esmart.table.model.DeskSignDO;

import java.util.List;
import java.util.Optional;

public interface DeskSignService {
    // 基本CRUD操作
    List<DeskSignDO> findAll();
    Optional<DeskSignDO> findById(Long id);
    DeskSignDO save(DeskSignDO deskSignDO);
    void deleteById(Long id);
    
    // 按条件查询
    Optional<DeskSignDO> findBySignCode(String signCode);
    List<DeskSignDO> findByBaseStationId(Long baseStationId);
    List<DeskSignDO> findByStatus(Integer status);
    
    // 业务功能方法
    DeskSignDO updateStatus(Long id, Integer status);
    DeskSignDO updatePowerMode(Long id, Integer powerMode);
    DeskSignDO updateClearStatus(Long id, Integer clearStatus);
    List<DeskSignDO> findActiveDeskSigns(); // 查找未删除的桌牌
    
    // 批量操作
    List<DeskSignDO> batchUpdateStatus(List<Long> ids, Integer status);
    
    // 软删除
    void softDelete(Long id);
}
