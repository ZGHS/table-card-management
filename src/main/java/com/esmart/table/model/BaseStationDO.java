package com.esmart.table.model;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 基站实体（对应数据库表：device_base_station）
 * 支持绑定桌牌、重启、搜索桌牌（基于WebSocket）
 */
@Data
@Entity
@Table(name = "device_base_station")
public class BaseStationDO {

    /**
     * 基站唯一ID（主键，自增）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * 基站编号（物理标识，如“BS-001”，唯一）
     */
    @Column(name = "station_code", nullable = false, unique = true, length = 50)
    private String stationCode;

    /**
     * 基站名称（如“一楼会议室基站”）
     */
    @Column(name = "station_name", nullable = false, length = 100)
    private String stationName;

    /**
     * 基站IP地址（WebSocket通信地址，如“192.168.1.100”）
     */
    @Column(name = "ip_address", nullable = false, length = 50)
    private String ipAddress;

    /**
     * 通信端口（WebSocket端口，如 8081）
     */
    @Column(name = "port")
    private Integer port;

    /**
     * 绑定状态（0：未绑定，1：已绑定场地）
     */
    @Column(name = "bind_status", nullable = false)
    private Integer bindStatus = 0;

    // 基站“拥有”一组桌牌
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "base_station_id") // 在桌牌表中创建 base_station_id 外键
    private List<DeskSignDO> deskSigns = new ArrayList<>();

    /**
     * 基站状态（0：离线，1：在线，2：故障）
     */
    @Column(name = "status", nullable = false)
    private Integer status = 0;

    /**
     * 最后在线时间（WebSocket连接成功时更新）
     */
    @Column(name = "last_online_time")
    private LocalDateTime lastOnlineTime;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /**
     * 更新时间（修改基站信息、重启时更新）
     */
    @UpdateTimestamp
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    /**
     * 备注（如“2024年5月更换过天线”）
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
