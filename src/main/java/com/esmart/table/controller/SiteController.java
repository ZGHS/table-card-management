package com.esmart.table.controller;

import com.esmart.table.model.SiteDO;
import com.esmart.table.service.SiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sites")
public class SiteController {
    
    @Autowired
    private SiteService siteService;
    
    // 获取所有场地
    @GetMapping
    public ResponseEntity<List<SiteDO>> getAllSites() {
        List<SiteDO> sites = siteService.findAll();
        return new ResponseEntity<>(sites, HttpStatus.OK);
    }
    
    // 根据ID获取场地
    @GetMapping("/{id}")
    public ResponseEntity<SiteDO> getSiteById(@PathVariable Long id) {
        return siteService.findById(id)
                .map(site -> new ResponseEntity<>(site, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // 根据场地编号获取场地
    @GetMapping("/code/{siteCode}")
    public ResponseEntity<SiteDO> getSiteByCode(@PathVariable String siteCode) {
        return siteService.findBySiteCode(siteCode)
                .map(site -> new ResponseEntity<>(site, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // 创建新场地
    @PostMapping
    public ResponseEntity<SiteDO> createSite(@RequestBody SiteDO siteDO) {
        SiteDO savedSite = siteService.save(siteDO);
        return new ResponseEntity<>(savedSite, HttpStatus.CREATED);
    }
    
    // 更新场地
    @PutMapping("/{id}")
    public ResponseEntity<SiteDO> updateSite(@PathVariable Long id, @RequestBody SiteDO siteDO) {
        return siteService.findById(id)
                .map(existingSite -> {
                    siteDO.setId(id); // 确保ID一致
                    SiteDO updatedSite = siteService.save(siteDO);
                    return new ResponseEntity<>(updatedSite, HttpStatus.OK);
                })
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // 删除场地
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSite(@PathVariable Long id) {
        if (siteService.findById(id).isPresent()) {
            siteService.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
