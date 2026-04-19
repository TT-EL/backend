package com.tongyin.application.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 更新用户信息请求DTO
 * <p>
 * 用于接收用户更新个人资料时的请求参数，支持更新昵称和头像。
 * 所有字段均为选填，仅更新非空字段。
 * </p>
 */
@Data
@Schema(description = "更新用户信息请求")
public class UpdateUserRequest {

    /** 新昵称，最长50个字符 */
    @Size(max = 50, message = "昵称长度不能超过50个字符")
    @Schema(description = "昵称", example = "New Nickname")
    private String nickname;

    /** 新头像URL，最长500个字符 */
    @Size(max = 500, message = "头像URL长度不能超过500个字符")
    @Schema(description = "头像URL", example = "https://example.com/avatar.png")
    private String avatar;
}
