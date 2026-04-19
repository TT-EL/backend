package com.tongyin.application.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 用户登录请求DTO
 * <p>
 * 用于接收用户登录时的凭证信息，包含用户名和密码。
 * </p>
 */
@Data
@Schema(description = "用户登录请求")
public class LoginRequest {

    /** 用户名 */
    @NotBlank(message = "用户名不能为空")
    @Schema(description = "用户名", example = "testuser")
    private String username;

    /** 登录密码 */
    @NotBlank(message = "密码不能为空")
    @Schema(description = "密码", example = "Password123")
    private String password;
}
