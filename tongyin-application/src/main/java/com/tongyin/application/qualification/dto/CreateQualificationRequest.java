package com.tongyin.application.qualification.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 创建资质请求DTO，用于接收前端创建资质证书的请求参数。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "创建资质请求")
public class CreateQualificationRequest {

    /** 关联公司ID */
    @NotNull(message = "公司ID不能为空")
    @Schema(description = "关联公司ID", example = "1", required = true)
    private Long companyId;

    /** 证书编号，全局唯一 */
    @NotBlank(message = "证书编号不能为空")
    @Schema(description = "证书编号", example = "D2310XXXXX", required = true)
    private String certNo;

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
