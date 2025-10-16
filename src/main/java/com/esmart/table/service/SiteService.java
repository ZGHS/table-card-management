package com.esmart.table.service;

import com.esmart.table.model.SiteDO;

import java.util.List;
import java.util.Optional;

public interface SiteService {
    List<SiteDO> findAll();
    Optional<SiteDO> findById(Long id);
    SiteDO save(SiteDO siteDO);
    void deleteById(Long id);
    Optional<SiteDO> findBySiteCode(String siteCode);
    Optional<SiteDO> findBySiteName(String siteName);
}
