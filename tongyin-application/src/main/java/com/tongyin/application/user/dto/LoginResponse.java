package com.tongyin.application.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户登录响应DTO
 * <p>
 * 登录成功后返回给客户端的响应数据，包含JWT访问令牌和用户基本信息。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "登录响应")
public class LoginResponse {

    /** JWT访问令牌 */
    @Schema(description = "访问令牌")
    private String accessToken;

    /** 令牌类型，固定为"Bearer" */
    @Schema(description = "令牌类型")
    private String tokenType;

    /** 令牌有效时长，单位：秒 */
    @Schema(description = "过期时间（秒）")
    private Long expiresIn;

    /** 登录用户的基本信息 */
    @Schema(description = "用户信息")
    private UserResponse user;
}
