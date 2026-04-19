package com.tongyin.application.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 用户注册请求DTO
 * <p>
 * 用于接收用户注册时的请求参数，包含用户的注册信息。
 * 携带JSR-303校验注解，确保请求参数的合法性。
 * </p>
 */
@Data
@Schema(description = "用户注册请求")
public class RegisterRequest {

    /** 用户名，3-20位，字母开头，仅含字母数字下划线 */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 20, message = "用户名长度必须在3-20个字符之间")
    @Pattern(regexp = "^[a-zA-Z][a-zA-Z0-9_]*$", message = "用户名必须以字母开头，只能包含字母、数字和下划线")
    @Schema(description = "用户名", example = "testuser")
    private String username;

    /** 密码，8-20位，必须包含大小写字母和数字 */
    @NotBlank(message = "密码不能为空")
    @Size(min = 8, max = 20, message = "密码长度必须在8-20个字符之间")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]+$", message = "密码必须包含大小写字母和数字")
    @Schema(description = "密码", example = "Password123")
    private String password;

    /** 邮箱地址，选填 */
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "邮箱格式不正确")
    @Schema(description = "邮箱", example = "test@example.com")
    private String email;

    /** 手机号码，选填，中国大陆手机号格式 */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @Schema(description = "手机号", example = "13800138000")
    private String phone;

    /** 用户昵称，选填，最长50个字符 */
    @Size(max = 50, message = "昵称长度不能超过50个字符")
    @Schema(description = "昵称", example = "Test User")
    private String nickname;
}
