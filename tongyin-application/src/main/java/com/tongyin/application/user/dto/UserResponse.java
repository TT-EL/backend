package com.tongyin.application.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户信息响应DTO
 * <p>
 * 用于返回用户的基本信息，不包含敏感字段（如密码）。
 * 在查询用户信息、注册、登录等场景中统一使用。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户信息响应")
public class UserResponse {

    /** 用户ID */
    @Schema(description = "用户ID")
    private Long id;

    /** 用户名 */
    @Schema(description = "用户名")
    private String username;

    /** 邮箱地址 */
    @Schema(description = "邮箱")
    private String email;

    /** 手机号码 */
    @Schema(description = "手机号")
    private String phone;

    /** 用户昵称 */
    @Schema(description = "昵称")
    private String nickname;

    /** 头像URL地址 */
    @Schema(description = "头像URL")
    private String avatar;

    /** 用户状态（ACTIVE/INACTIVE/LOCKED） */
    @Schema(description = "用户状态")
    private String status;
}
