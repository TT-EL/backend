package com.tongyin.application.qualification.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 更新资质请求DTO，用于接收前端更新资质证书的请求参数。
 * 所有字段均为可选，仅更新非空字段。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "更新资质请求")
public class UpdateQualificationRequest {

    /** 资质范围 */
    @Schema(description = "资质范围", example = "建筑工程施工总承包壹级、市政公用工程施工总承包贰级")
    private String certScope;

    /** 发证机关 */
    @Schema(description = "发证机关", example = "浙江省住房和城乡建设厅")
    private String issueAuthority;

    /** 有效期起始日期 */
    @Schema(description = "有效期起始日期", example = "2023-01-01")
    private LocalDate validFrom;

    /** 有效期截止日期 */
    @Schema(description = "有效期截止日期", example = "2028-01-01")
    private LocalDate validTo;

    /** 证书状态 */
    @Schema(description = "证书状态", example = "正常")
    private String certStatus;

    /** 描述信息 */
    @Schema(description = "描述")
    private String description;
}
