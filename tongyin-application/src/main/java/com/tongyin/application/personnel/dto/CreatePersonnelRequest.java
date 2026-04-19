package com.tongyin.application.personnel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 创建人员请求DTO
 * <p>
 * 用于接收前端创建人员的请求参数，包含人员的核心业务信息。
 * 真实姓名为必填字段。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "创建人员请求")
public class CreatePersonnelRequest {
    @Schema(description = "所属公司ID", example = "1")
    private Long companyId;

    @NotBlank(message = "真实姓名不能为空")
    @Schema(description = "真实姓名", example = "张三", required = true)
    private String realName;

    @Schema(description = "身份证号（加密存储）", example = "330102199001011234")
    private String idCardNo;

    @Schema(description = "手机号", example = "13800138000")
    private String mobile;

    @Schema(description = "入职日期", example = "2020-03-15")
    private LocalDate entryDate;

    @Schema(description = "状态：在职、离职、兼职、挂证", example = "在职")
    private String status;

    @Schema(description = "描述")
    private String description;
}
