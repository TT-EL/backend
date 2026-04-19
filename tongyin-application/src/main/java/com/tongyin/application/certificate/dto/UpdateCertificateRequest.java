package com.tongyin.application.certificate.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 更新证书请求DTO。
 * <p>
 * 用于接收前端提交的证书信息更新请求参数。
 * 所有字段均为可选，仅非空字段会被更新到证书聚合根中。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "更新证书请求")
public class UpdateCertificateRequest {
    /**
     * 证书名称，如一级建造师、高级工程师等
     */
    @Schema(description = "证书名称：一级建造师、高级工程师等", example = "一级建造师")
    private String certName;

    /**
     * 证书编号/注册号
     */
    @Schema(description = "证书编号/注册号", example = "ZJ2020001234")
    private String certNo;

    /**
     * 注册专业，如建筑工程、市政公用工程等
     */
    @Schema(description = "注册专业：建筑工程、市政公用等", example = "建筑工程")
    private String major;

    /**
     * 发证机关，如住建部、省人社厅等
     */
    @Schema(description = "发证机关：住建部、人社厅等", example = "浙江省住房和城乡建设厅")
    private String issueAuthority;

    /**
     * 发证日期
     */
    @Schema(description = "发证日期", example = "2020-06-01")
    private LocalDate issueDate;

    /**
     * 有效期至
     */
    @Schema(description = "有效期至", example = "2025-06-01")
    private LocalDate expireDate;

    /**
     * 描述信息
     */
    @Schema(description = "描述")
    private String description;
}
