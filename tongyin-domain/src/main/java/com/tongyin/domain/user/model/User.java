package com.tongyin.domain.user.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户聚合根
 * <p>
 * 系统用户的核心领域模型，承载用户的身份信息和生命周期管理。
 * 在DDD中作为聚合根，统一管理用户状态变更，确保业务规则的完整性。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    /** 用户ID，唯一标识 */
    private Long id;

    /** 用户名，用于登录 */
    private String username;

    /** 加密后的密码 */
    private String password;

    /** 邮箱地址 */
    private String email;

    /** 手机号码 */
    private String phone;

    /** 用户昵称 */
    private String nickname;

    /** 头像URL地址 */
    private String avatar;

    /** 用户状态枚举 */
    private UserStatus status;

    /** 创建人 */
    private String createdBy;

    /** 创建时间 */
    private LocalDateTime createDateTime;

    /** 最后更新人 */
    private String lastUpdateBy;

    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;

    /** 删除标识，Y为已删除 */
    private String deleteFlag;

    /** 删除标识常量：已删除 */
    public static final String DELETED_YES = "Y";

    /** 删除标识常量：未删除 */
    public static final String DELETED_NO = "N";

    /**
     * 判断用户是否处于激活状态
     *
     * @return 用户是否激活
     */
    public boolean isActive() {
        return UserStatus.ACTIVE.equals(this.status) && !isDeleted();
    }

    /**
     * 判断用户是否已删除
     *
     * @return 是否已删除
     */
    public boolean isDeleted() {
        return DELETED_YES.equals(this.deleteFlag);
    }

    /**
     * 激活用户
     */
    public void activate() {
        this.status = UserStatus.ACTIVE;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 停用用户
     */
    public void deactivate() {
        this.status = UserStatus.INACTIVE;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记用户为已删除
     */
    public void markAsDeleted() {
        this.deleteFlag = DELETED_YES;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新用户资料
     *
     * @param nickname 新昵称，为空则不更新
     * @param avatar   新头像URL，为空则不更新
     */
    public void updateProfile(String nickname, String avatar) {
        if (nickname != null && !nickname.isBlank()) {
            this.nickname = nickname;
        }
        if (avatar != null && !avatar.isBlank()) {
            this.avatar = avatar;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 修改用户密码
     *
     * @param newPassword 新的加密密码
     */
    public void changePassword(String newPassword) {
        this.password = newPassword;
        this.lastUpdateDateTime = LocalDateTime.now();
    }
}