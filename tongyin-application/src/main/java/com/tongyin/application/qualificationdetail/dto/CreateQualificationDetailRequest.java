package com.tongyin.application.qualificationdetail.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 创建资质明细请求DTO
 * <p>
 * 用于接收前端创建资质明细的请求参数，包含必要的校验注解。
 * 属于DDD应用层数据传输对象。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "创建资质明细请求")
public class CreateQualificationDetailRequest {
    /** 资质证书ID，必填 */
    @NotNull(message = "资质ID不能为空")
    @Schema(description = "资质ID", example = "1", required = true)
    private Long qualificationId;

    /** 资质序列编码（A-施工总承包、B-专业承包、C-施工劳务），必填 */
    @NotBlank(message = "资质序列不能为空")
    @Schema(description = "资质序列：A-施工总承包、B-专业承包、C-施工劳务", example = "A", required = true)
    private String seqCode;

    /** 资质级别编码（0-特级、1-一级、2-二级、3-三级） */
    @Schema(description = "资质级别：0-特级、1-一级、2-二级、3-三级", example = "1")
    private String levelCode;

    /** 资质类别/专业 */
    @Schema(description = "资质类别/专业", example = "建筑工程")
    private String specCode;

    /** 是否为主项（Y-是、N-否），默认为N */
    @Schema(description = "是否为主项：Y是，N否", example = "N", defaultValue = "N")
    private String isPrimary;

    /** 描述 */
    @Schema(description = "描述")
    private String description;
}
