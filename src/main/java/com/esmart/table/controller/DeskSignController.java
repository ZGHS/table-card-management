package com.esmart.table.controller;

import com.esmart.table.model.DeskSignDO;
import com.esmart.table.service.DeskSignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/desksigns")
public class DeskSignController {

    @Autowired
    private DeskSignService deskSignService;

    // 获取所有桌牌
    @GetMapping
    public List<DeskSignDO> getAllDeskSigns() {
        return deskSignService.findAll();
    }

    // 根据ID获取桌牌
    @GetMapping("/{id}")
    public ResponseEntity<DeskSignDO> getDeskSignById(@PathVariable Long id) {
        return deskSignService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 创建桌牌
    @PostMapping
    public DeskSignDO createDeskSign(@RequestBody DeskSignDO deskSignDO) {
        return deskSignService.save(deskSignDO);
    }

    // 更新桌牌
    @PutMapping("/{id}")
    public ResponseEntity<DeskSignDO> updateDeskSign(@PathVariable Long id, @RequestBody DeskSignDO deskSignDetails) {
        return deskSignService.findById(id)
                .map(deskSign -> {
                    deskSign.setSignName(deskSignDetails.getSignName());
                    deskSign.setBaseStationDO(deskSignDetails.getBaseStationDO());
                    deskSign.setStatus(deskSignDetails.getStatus());
                    deskSign.setPowerMode(deskSignDetails.getPowerMode());
                    deskSign.setClearStatus(deskSignDetails.getClearStatus());
                    deskSign.setAttributes(deskSignDetails.getAttributes());
                    deskSign.setRemark(deskSignDetails.getRemark());
                    
                    DeskSignDO updated = deskSignService.save(deskSign);
                    return ResponseEntity.ok(updated);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 删除桌牌
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDeskSign(@PathVariable Long id) {
        return deskSignService.findById(id)
                .map(deskSign -> {
                    deskSignService.deleteById(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 软删除桌牌
    @PutMapping("/{id}/soft-delete")
    public ResponseEntity<Void> softDeleteDeskSign(@PathVariable Long id) {
        return deskSignService.findById(id)
                .map(deskSign -> {
                    deskSignService.softDelete(id);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 根据基站ID查询桌牌
    @GetMapping("/base-station/{baseStationId}")
    public List<DeskSignDO> getDeskSignsByBaseStation(@PathVariable Long baseStationId) {
        return deskSignService.findByBaseStationId(baseStationId);
    }

    // 根据状态查询桌牌
    @GetMapping("/status/{status}")
    public List<DeskSignDO> getDeskSignsByStatus(@PathVariable Integer status) {
        return deskSignService.findByStatus(status);
    }

    // 更新桌牌状态
    @PutMapping("/{id}/status")
    public ResponseEntity<DeskSignDO> updateStatus(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        Integer status = request.get("status");
        if (status == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            DeskSignDO updated = deskSignService.updateStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 更新功耗模式
    @PutMapping("/{id}/power-mode")
    public ResponseEntity<DeskSignDO> updatePowerMode(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        Integer powerMode = request.get("powerMode");
        if (powerMode == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            DeskSignDO updated = deskSignService.updatePowerMode(id, powerMode);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 更新预存清屏状态
    @PutMapping("/{id}/clear-status")
    public ResponseEntity<DeskSignDO> updateClearStatus(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        Integer clearStatus = request.get("clearStatus");
        if (clearStatus == null) {
            return ResponseEntity.badRequest().build();
        }
        try {
            DeskSignDO updated = deskSignService.updateClearStatus(id, clearStatus);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // 批量更新状态
    @PutMapping("/batch-status")
    public ResponseEntity<List<DeskSignDO>> batchUpdateStatus(@RequestBody Map<String, Object> request) {
        try {
            List<Long> ids = (List<Long>) request.get("ids");
            Integer status = ((Number) request.get("status")).intValue();
            
            List<DeskSignDO> updated = deskSignService.batchUpdateStatus(ids, status);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // 获取未删除的桌牌
    @GetMapping("/active")
    public List<DeskSignDO> getActiveDeskSigns() {
        return deskSignService.findActiveDeskSigns();
    }
}
