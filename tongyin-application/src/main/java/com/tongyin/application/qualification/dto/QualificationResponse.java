package com.tongyin.application.qualification.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 资质响应DTO，用于向前端返回资质证书的详细信息。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "资质响应")
public class QualificationResponse {

    /** 资质ID */
    @Schema(description = "资质ID")
    private Long qualificationId;

    /** 关联公司ID */
    @Schema(description = "关联公司ID")
    private Long companyId;

    /** 证书编号 */
    @Schema(description = "证书编号")
    private String certNo;

    /** 资质范围 */
    @Schema(description = "资质范围")
    private String certScope;

    /** 发证机关 */
    @Schema(description = "发证机关")
    private String issueAuthority;

    /** 有效期起始日期 */
    @Schema(description = "有效期起始日期")
    private LocalDate validFrom;

    /** 有效期截止日期 */
    @Schema(description = "有效期截止日期")
    private LocalDate validTo;

    /** 证书状态 */
    @Schema(description = "证书状态")
    private String certStatus;

    /** 是否已过期 */
    @Schema(description = "是否已过期")
    private Boolean expired;

    /** 创建人 */
    @Schema(description = "创建人")
    private String createdBy;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private LocalDateTime createDateTime;

    /** 更新人 */
    @Schema(description = "更新人")
    private String lastUpdateBy;

    /** 更新时间 */
    @Schema(description = "更新时间")
    private LocalDateTime lastUpdateDateTime;

    /** 描述信息 */
    @Schema(description = "描述")
    private String description;
}
