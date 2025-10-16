package com.esmart.table.model;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 会议实体（对应数据库表：sys_meeting）
 * 支持关联场地、预存内容、切换桌牌内容
 */
@Data
@Entity
@Table(name = "sys_meeting")
public class MeetingDO {

    /**
     * 会议唯一ID（主键，自增）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * 会议编号（如“MEET-20240601-001”，唯一）
     */
    @Column(name = "meeting_code", nullable = false, unique = true, length = 50)
    private String meetingCode;

    /**
     * 会议名称（如“2024年第二季度工作会议”，必填）
     */
    @Column(name = "meeting_name", nullable = false, length = 200)
    private String meetingName;

    /**
     * 关联场地ID（会议举办场地，文档“添加会议”功能）
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "site_id", referencedColumnName = "id", nullable = false)
    private SiteDO siteDO;

    /**
     * 会议开始时间
     */
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    /**
     * 会议结束时间
     */
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    /**
     * 预存内容（桌牌显示的会议相关内容，如JSON格式：{"title":"会议主题","speaker":"主讲人"}）
     */
    @Column(name = "prestore_content", columnDefinition = "TEXT")
    private String prestoreContent;

    /**
     * 当前使用的模板ID（关联模板表，切换内容时更新模板）
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_template_id", referencedColumnName = "id")
    private TemplateDO currentTemplateDO;

    /**
     * 会议状态（0：未开始，1：进行中，2：已结束，3：已取消）
     */
    @Column(name = "status", nullable = false)
    private Integer status = 0;

    /**
     * 创建人ID（关联用户表，创建会议的用户）
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "create_user_id", referencedColumnName = "id", nullable = false)
    private UserDO createUserDO;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /**
     * 更新时间（修改会议信息、切换内容时更新）
     */
    @UpdateTimestamp
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    /**
     * 备注（如“需提前30分钟调试桌牌”）
     */
    @Column(name = "remark", length = 500)
    private String remark;
}
