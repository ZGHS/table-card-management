package com.esmart.table.model;


import com.esmart.table.common.TemplateType;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 模板实体（对应数据库表：sys_template）
 * 支持公共/自定义模板、导入导出、下发（含失败重发）
 */
@Data
@Entity
@Table(name = "sys_template")
public class TemplateDO {

    /**
     * 模板唯一ID（主键，自增）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * 模板名称（如“会议桌牌模板V1”，必填）
     */
    @Column(name = "template_name", nullable = false, length = 100)
    private String templateName;

    /**
     * 模板类型（0：公共模板，1：自定义模板，文档“公共模板/自定义模板”分类）
     */
//    @Column(name = "template_type", nullable = false)
//    private Integer templateType;

    // 实体类中替换字段
    @Column(name = "template_type", nullable = false)
    @Enumerated(EnumType.ORDINAL) // 数据库存储枚举序号（0/1）
    private TemplateType templateType;

    /**
     * 模板数据结构（存储JSON字符串，文档中给出的模板JSON示例）
     * 如：{"attrs":{"cardType":4,"width":800,...},"children":[...]}
     */
    @Column(name = "template_json", nullable = false, columnDefinition = "TEXT") // 长文本存储
    private String templateJson;

    /**
     * 桌牌类型（对应模板JSON中的 cardType，如 1：横版，4：竖版）
     */
    @Column(name = "card_type", nullable = false)
    private Integer cardType;

    /**
     * 模板尺寸（宽，单位：像素，对应模板JSON中的 width）
     */
    @Column(name = "width", nullable = false)
    private Integer width;

    /**
     * 模板尺寸（高，单位：像素，对应模板JSON中的 height）
     */
    @Column(name = "height", nullable = false)
    private Integer height;

    /**
     * 创建人ID（关联用户表，自定义模板归属用户，公共模板可设为0）
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "create_user_id", referencedColumnName = "id")
    private UserDO createUserDO;

    /**
     * 下发状态（0：未下发，1：下发中，2：下发成功，3：下发失败，文档“下发/失败重发”功能）
     */
    @Column(name = "issue_status")
    private Integer issueStatus = 0;

    /**
     * 分享状态（0：未分享，1：可分享，文档“自定义模板-分享”功能）
     */
    @Column(name = "share_status")
    private Integer shareStatus = 0;

    /**
     * 创建时间
     */
    @CreationTimestamp
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /**
     * 更新时间（修改模板、下发时更新）
     */
    @UpdateTimestamp
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    /**
     * 备注（如“用于季度会议，包含单位、姓名、职位字段”）
     */
    @Column(name = "remark", length = 500)
    private String remark;


    @Column(name = "is_deleted", nullable = false)
    private Boolean isDeleted = false; // 默认未删除
}
