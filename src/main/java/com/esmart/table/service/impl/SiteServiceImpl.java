package com.esmart.table.service.impl;

import com.esmart.table.model.SiteDO;
import com.esmart.table.repository.SiteRepository;
import com.esmart.table.service.SiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class SiteServiceImpl implements SiteService {
    
    @Autowired
    private SiteRepository siteRepository;
    
    @Override
    public List<SiteDO> findAll() {
        return siteRepository.findAll();
    }
    
    @Override
    public Optional<SiteDO> findById(Long id) {
        return siteRepository.findById(id);
    }
    
    @Override
    @Transactional
    public SiteDO save(SiteDO siteDO) {
        return siteRepository.save(siteDO);
    }
    
    @Override
    @Transactional
    public void deleteById(Long id) {
        siteRepository.deleteById(id);
    }
    
    @Override
    public Optional<SiteDO> findBySiteCode(String siteCode) {
        return siteRepository.findBySiteCode(siteCode);
    }
    
    @Override
    public Optional<SiteDO> findBySiteName(String siteName) {
        return siteRepository.findBySiteName(siteName);
    }
}
