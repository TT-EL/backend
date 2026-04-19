package com.tongyin.application.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 修改密码请求DTO
 * <p>
 * 用于接收用户修改密码时的请求参数，需提供原密码和新密码。
 * </p>
 */
@Data
@Schema(description = "修改密码请求")
public class ChangePasswordRequest {

    /** 原密码 */
    @NotBlank(message = "原密码不能为空")
    @Schema(description = "原密码")
    private String oldPassword;

    /** 新密码，8-20个字符 */
    @NotBlank(message = "新密码不能为空")
    @Size(min = 8, max = 20, message = "密码长度必须在8-20个字符之间")
    @Schema(description = "新密码")
    private String newPassword;
}
