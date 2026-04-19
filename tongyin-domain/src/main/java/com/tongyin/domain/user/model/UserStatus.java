package com.tongyin.domain.user.model;

/**
 * 用户状态枚举
 * <p>
 * 定义用户账号在系统中的生命周期状态，用于控制用户的访问权限和行为。
 * </p>
 * <ul>
 *     <li>{@link #ACTIVE} - 激活状态，用户可正常使用系统</li>
 *     <li>{@link #INACTIVE} - 停用状态，用户被管理员停用</li>
 *     <li>{@link #LOCKED} - 锁定状态，用户因安全原因被锁定</li>
 * </ul>
 */
public enum UserStatus {

    /** 激活状态，用户可正常登录和使用系统 */
    ACTIVE,

    /** 停用状态，用户被停用，无法登录 */
    INACTIVE,

    /** 锁定状态，用户因安全策略被锁定 */
    LOCKED
}
