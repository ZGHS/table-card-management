package com.esmart.table.repository;

import com.esmart.table.model.SiteDO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SiteRepository extends JpaRepository<SiteDO, Long> {
    // 自动生成基础CRUD方法
    Optional<SiteDO> findBySiteCode(String siteCode);

    // 可以根据需要添加自定义查询方法（Spring Data JPA会自动实现）
    Optional<SiteDO> findBySiteName(String siteName);
}
