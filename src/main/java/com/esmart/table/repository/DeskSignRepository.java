package com.esmart.table.repository;

import com.esmart.table.model.DeskSignDO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeskSignRepository extends JpaRepository<DeskSignDO, Long> {
    // 根据桌牌编号查询
    Optional<DeskSignDO> findBySignCode(String signCode);
    
    // 根据基站ID查询桌牌列表
    List<DeskSignDO> findByBaseStationDOId(Long baseStationId);
    
    // 根据状态查询桌牌列表
    List<DeskSignDO> findByStatus(Integer status);
    
    // 查找未删除的桌牌
    List<DeskSignDO> findByIsDeletedFalse();
    
    // 根据基站ID和状态查询
    List<DeskSignDO> findByBaseStationDOIdAndStatus(Long baseStationId, Integer status);
}