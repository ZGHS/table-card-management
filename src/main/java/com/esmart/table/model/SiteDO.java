package com.esmart.table.model;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 场地实体（对应数据库表：sys_site）
 * 支持管理基站/桌牌、标记会议场地、查看详情
 */
@Data
@Entity
@Table(name = "sys_site")
public class SiteDO {

    /**
     * 场地唯一ID（主键，自增）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * 场地编号（如“ROOM-001”，唯一）
     */
    @Column(name = "site_code", nullable = false, unique = true, length = 50)
    private String siteCode;

    /**
     * 场地名称（如“第一会议室”，必填）
     */
    @Column(name = "site_name", nullable = false, length = 100)
    private String siteName;

    /**
     * 场地类型（0：会议室，1：报告厅，2：展厅，文档“标记会议场地”功能）
     */
    @Column(name = "site_type", nullable = false)
    private Integer siteType;

    /**
     * 场地容量（可容纳人数，如 50）
     */
//    @Column(name = "capacity")
//    private Integer capacity;

    /**
     * 场地位置（如“一楼东侧”）
     */
//    @Column(name = "location", length = 200)
//    private String location;

    /**
     * 场地状态（0：未启用，1：启用，2：维护中）
     */
    @Column(name = "status", nullable = false)
    private Integer status = 1;

    // 场地“拥有”一组基站，但基站无需知道场地
    // 当从列表中移除基站时，只解除关联，不删除基站 (orphanRemoval = false)
    @OneToMany
    @JoinColumn(name = "site_id") // 在基站表中创建 site_id 外键
    private List<BaseStationDO> baseStations = new ArrayList<>();

    // 场地也可以直接“拥有”一组桌牌，方便直接查询
    @OneToMany
    @JoinColumn(name = "site_id") // 如果你决定在桌牌表也加 site_id 外键
    private List<DeskSignDO> deskSigns = new ArrayList<>();

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /**
     * 更新时间（修改场地信息时更新）
     */
    @UpdateTimestamp
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    /**
     * 备注（如“配备投影、音响”）
     */
    @Column(name = "remark", length = 500)
    private String remark;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false; // 默认未删除
}
