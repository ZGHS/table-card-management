package com.esmart.table.controller;

import com.esmart.table.model.BaseStationDO;
import com.esmart.table.service.BaseStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/base-stations")
@CrossOrigin(origins = {"http://127.0.0.1:3000", "http://localhost:3000"},
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class BaseStationController {

    @Autowired
    private BaseStationService baseStationService;

    // 获取所有基站
    @GetMapping
    public ResponseEntity<List<BaseStationDO>> getAllBaseStations() {
        List<BaseStationDO> baseStations = baseStationService.findAll();
        return new ResponseEntity<>(baseStations, HttpStatus.OK);
    }

    // 根据ID获取基站
    @GetMapping("/{id}")
    public ResponseEntity<BaseStationDO> getBaseStationById(@PathVariable Long id) {
        return baseStationService.findById(id)
                .map(station -> new ResponseEntity<>(station, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 根据基站编号获取基站
    @GetMapping("/code/{stationCode}")
    public ResponseEntity<BaseStationDO> getBaseStationByCode(@PathVariable String stationCode) {
        return baseStationService.findByStationCode(stationCode)
                .map(station -> new ResponseEntity<>(station, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 根据IP地址获取基站
    @GetMapping("/ip/{ipAddress}")
    public ResponseEntity<BaseStationDO> getBaseStationByIp(@PathVariable String ipAddress) {
        return baseStationService.findByIpAddress(ipAddress)
                .map(station -> new ResponseEntity<>(station, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 创建新基站
    @PostMapping
    public ResponseEntity<BaseStationDO> createBaseStation(@RequestBody BaseStationDO baseStationDO) {
        BaseStationDO savedStation = baseStationService.save(baseStationDO);
        return new ResponseEntity<>(savedStation, HttpStatus.CREATED);
    }

    // 更新基站
    @PutMapping("/{id}")
    public ResponseEntity<BaseStationDO> updateBaseStation(@PathVariable Long id, @RequestBody BaseStationDO baseStationDO) {
        return baseStationService.findById(id)
                .map(existingStation -> {
                    baseStationDO.setId(id); // 确保ID一致
                    BaseStationDO updatedStation = baseStationService.save(baseStationDO);
                    return new ResponseEntity<>(updatedStation, HttpStatus.OK);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 删除基站
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBaseStation(@PathVariable Long id) {
        if (baseStationService.findById(id).isPresent()) {
            baseStationService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
