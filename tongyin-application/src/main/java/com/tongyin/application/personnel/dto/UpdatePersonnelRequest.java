package com.tongyin.application.personnel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 更新人员请求DTO
 * <p>
 * 用于接收前端更新人员基本信息的请求参数。
 * 所有字段均为可选，为空的字段不会更新。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "更新人员请求")
public class UpdatePersonnelRequest {
    @Schema(description = "真实姓名", example = "张三")
    private String realName;

    @Schema(description = "身份证号（加密存储）", example = "330102199001011234")
    private String idCardNo;

    @Schema(description = "手机号", example = "13800138000")
    private String mobile;

    @Schema(description = "入职日期", example = "2020-03-15")
    private LocalDate entryDate;

    @Schema(description = "描述")
    private String description;
}
