package com.tongyin.application.certificate.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 创建证书请求DTO。
 * <p>
 * 用于接收前端提交的证书创建请求参数，包含证书的核心业务字段。
 * 通过Jakarta Validation注解进行参数校验。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "创建证书请求")
public class CreateCertificateRequest {
    /**
     * 关联人员全局ID
     */
    @NotBlank(message = "人员ID不能为空")
    @Schema(description = "关联人员全局ID", example = "550e8400-e29b-41d4-a716-446655440000", required = true)
    private String globalUserId;

    /**
     * 证书大类：注册类、职称类、岗位类、特种作业类
     */
    @NotBlank(message = "证书类型不能为空")
    @Schema(description = "证书大类：注册类、职称类、岗位类、特种作业类", example = "注册类", required = true)
    private String certType;

    /**
     * 证书名称，如一级建造师、高级工程师等
     */
    @NotBlank(message = "证书名称不能为空")
    @Schema(description = "证书名称：一级建造师、高级工程师等", example = "一级建造师", required = true)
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
