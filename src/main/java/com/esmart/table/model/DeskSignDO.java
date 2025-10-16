package com.esmart.table.model;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 桌牌实体（对应数据库表：device_desk_sign）
 * 支持绑定基站/场地、功耗切换、预存清屏、导入导出
 */
@Data
@Entity
@Table(name = "device_desk_sign")
public class DeskSignDO {

    /**
     * 桌牌唯一ID（主键，自增）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * 桌牌编号（物理标识，如“DS-001”，唯一）
     */
    @Column(name = "sign_code", nullable = false, unique = true, length = 50)
    private String signCode;

    /**
     * 桌牌名称（如“一号桌桌牌”）
     */
    @Column(name = "sign_name", nullable = false, length = 100)
    private String signName;

    /**
     * 绑定的基站ID（关联基站表，通过基站搜索并绑定）
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "base_station_id", referencedColumnName = "id")
    private BaseStationDO baseStationDO;

    /**
     * 桌牌状态（0：未激活，1：正常，2：故障，3：已停用）
     */
    @Column(name = "status", nullable = false)
    private Integer status = 0;

    /**
     * 功耗模式（0：节能模式，1：正常模式，文档“切换桌牌功耗”功能）
     */
    @Column(name = "power_mode", nullable = false)
    private Integer powerMode = 1;

    /**
     * 预存清屏状态（0：未清屏，1：已清屏，文档“预存清屏”功能）
     */
    @Column(name = "clear_status", nullable = false)
    private Integer clearStatus = 0;

    /**
     * 最后一次内容更新时间（下发模板/预存内容时更新）
     */
    @Column(name = "last_content_time")
    private LocalDateTime lastContentTime;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /**
     * 更新时间（修改桌牌信息、切换功耗时更新）
     */
    @UpdateTimestamp
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    /**
     * 备注（如“屏幕尺寸：7英寸”）
     */
    @Column(name = "remark", length = 500)
    private String remark;


    /**
     * 属性字段（JSON格式字符串，存储动态属性键值对）
     */
    @Column(name = "attributes", columnDefinition = "TEXT")
    private String attributes;

    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false; // 默认未删除
}
