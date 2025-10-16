package com.esmart.table.model;


import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

/**
 * 用户实体（对应数据库表：sys_user）
 * 支持注册、登录、忘记密码、个人信息修改
 */
@Data
@Entity
@Table(name = "sys_user",
        uniqueConstraints = {@UniqueConstraint(columnNames = "username")}) // 用户名唯一
public class UserDO {

    /**
     * 用户唯一ID（主键，自增）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    /**
     * 用户名（登录账号，唯一）
     */
    @Column(name = "username", nullable = false, length = 50)
    private String username;

    /**
     * 密码（存储加密后的密文，如 BCrypt 加密）
     */
    @Column(name = "password", nullable = false, length = 100)
    private String password;

    /**
     * 手机号（用于忘记密码、登录验证）
     */
    @Column(name = "phone", length = 20)
    private String phone;

    /**
     * 邮箱（可选，用于通知）
     */
    @Column(name = "email", length = 100)
    private String email;

    /**
     * 用户状态（0：禁用，1：正常）
     */
    @Column(name = "status", nullable = false)
    private Integer status = 1; // 默认正常

    /**
     * 创建时间（自动填充，不允许手动修改）
     */
    @CreationTimestamp
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;

    /**
     * 最后更新时间（自动填充，修改个人信息时更新）
     */
    @UpdateTimestamp
    @Column(name = "update_time", nullable = false)
    private LocalDateTime updateTime;

    /**
     * 备注（可选，如用户所属部门）
     */
    @Column(name = "remark", length = 500)
    private String remark;
}