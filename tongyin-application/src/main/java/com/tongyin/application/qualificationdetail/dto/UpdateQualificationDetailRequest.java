package com.tongyin.application.qualificationdetail.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 更新资质明细请求DTO
 * <p>
 * 用于接收前端更新资质明细的请求参数，所有字段均为可选，
 * 仅传递需要更新的字段，null值字段将被忽略。
 * 属于DDD应用层数据传输对象。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "更新资质明细请求")
public class UpdateQualificationDetailRequest {
    /** 资质序列编码（A-施工总承包、B-专业承包、C-施工劳务） */
    @Schema(description = "资质序列：A-施工总承包、B-专业承包、C-施工劳务", example = "A")
    private String seqCode;

    /** 资质级别编码（0-特级、1-一级、2-二级、3-三级） */
    @Schema(description = "资质级别：0-特级、1-一级、2-二级、3-三级", example = "1")
    private String levelCode;

    /** 资质类别/专业 */
    @Schema(description = "资质类别/专业", example = "建筑工程")
    private String specCode;

    /** 是否为主项（Y-是、N-否） */
    @Schema(description = "是否为主项：Y是，N否", example = "Y")
    private String isPrimary;

    /** 描述 */
    @Schema(description = "描述")
    private String description;
}
