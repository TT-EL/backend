package com.tongyin.application.qualificationdetail.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 资质明细响应DTO
 * <p>
 * 用于向前端返回资质明细的完整信息，包含编码值和对应的中文描述。
 * 属于DDD应用层数据传输对象。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "资质明细响应")
public class QualificationDetailResponse {
    /** 资质明细ID */
    @Schema(description = "资质明细ID")
    private Long qualificationDetailId;

    /** 资质证书ID */
    @Schema(description = "资质ID")
    private Long qualificationId;

    /** 资质序列编码 */
    @Schema(description = "资质序列")
    private String seqCode;

    /** 资质序列中文描述 */
    @Schema(description = "资质序列描述")
    private String seqCodeDesc;

    /** 资质级别编码 */
    @Schema(description = "资质级别")
    private String levelCode;

    /** 资质级别中文描述 */
    @Schema(description = "资质级别描述")
    private String levelCodeDesc;

    /** 资质类别/专业 */
    @Schema(description = "资质类别/专业")
    private String specCode;

    /** 是否为主项 */
    @Schema(description = "是否为主项")
    private String isPrimary;

    /** 创建人 */
    @Schema(description = "创建人")
    private String createdBy;

    /** 创建时间 */
    @Schema(description = "创建时间")
    private LocalDateTime createDateTime;

    /** 最后更新人 */
    @Schema(description = "更新人")
    private String lastUpdateBy;

    /** 最后更新时间 */
    @Schema(description = "更新时间")
    private LocalDateTime lastUpdateDateTime;

    /** 描述 */
    @Schema(description = "描述")
    private String description;
}
