package com.tongyin.application.personnel.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 人员响应DTO
 * <p>
 * 用于向前端返回人员信息的响应数据，包含人员的完整业务信息和审计字段。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "人员响应")
public class PersonnelResponse {
    @Schema(description = "人员ID")
    private Long personnelId;

    @Schema(description = "全局唯一标识UUID")
    private String globalUserId;

    @Schema(description = "业务主键")
    private String businessKey;

    @Schema(description = "所属公司ID")
    private Long companyId;

    @Schema(description = "真实姓名")
    private String realName;

    @Schema(description = "身份证号")
    private String idCardNo;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "入职日期")
    private LocalDate entryDate;

    @Schema(description = "状态：在职、离职、兼职、挂证")
    private String status;

    @Schema(description = "创建人")
    private String createdBy;

    @Schema(description = "创建时间")
    private LocalDateTime createDateTime;

    @Schema(description = "更新人")
    private String lastUpdateBy;

    @Schema(description = "更新时间")
    private LocalDateTime lastUpdateDateTime;

    @Schema(description = "描述")
    private String description;
}
