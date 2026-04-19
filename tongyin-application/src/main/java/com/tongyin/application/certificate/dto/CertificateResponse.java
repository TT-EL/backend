package com.tongyin.application.certificate.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 证书响应DTO。
 * <p>
 * 用于向前端返回证书的完整信息，包含从领域模型转换的基础字段
 * 以及计算得出的过期状态（expired、expiringSoon）。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "证书响应")
public class CertificateResponse {
    /**
     * 证书技术主键
     */
    @Schema(description = "证书ID")
    private Long certificateId;

    /**
     * 证书唯一标识UUID
     */
    @Schema(description = "证书唯一标识UUID")
    private String certId;

    /**
     * 关联人员全局ID
     */
    @Schema(description = "关联人员全局ID")
    private String globalUserId;

    /**
     * 证书大类：注册类、职称类、岗位类、特种作业类
     */
    @Schema(description = "证书大类：注册类、职称类、岗位类、特种作业类")
    private String certType;

    /**
     * 证书名称
     */
    @Schema(description = "证书名称")
    private String certName;

    /**
     * 证书编号/注册号
     */
    @Schema(description = "证书编号/注册号")
    private String certNo;

    /**
     * 注册专业
     */
    @Schema(description = "注册专业")
    private String major;

    /**
     * 发证机关
     */
    @Schema(description = "发证机关")
    private String issueAuthority;

    /**
     * 发证日期
     */
    @Schema(description = "发证日期")
    private LocalDate issueDate;

    /**
     * 有效期至
     */
    @Schema(description = "有效期至")
    private LocalDate expireDate;

    /**
     * 证书状态：正常、延续中、注销、被扣证
     */
    @Schema(description = "状态：正常、延续中、注销、被扣证")
    private String status;

    /**
     * 是否已过期（计算字段）
     */
    @Schema(description = "是否已过期")
    private Boolean expired;

    /**
     * 是否即将过期，30天内到期（计算字段）
     */
    @Schema(description = "是否即将过期(30天内)")
    private Boolean expiringSoon;

    /**
     * 创建人
     */
    @Schema(description = "创建人")
    private String createdBy;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private LocalDateTime createDateTime;

    /**
     * 最后更新人
     */
    @Schema(description = "更新人")
    private String lastUpdateBy;

    /**
     * 最后更新时间
     */
    @Schema(description = "更新时间")
    private LocalDateTime lastUpdateDateTime;

    /**
     * 描述信息
     */
    @Schema(description = "描述")
    private String description;
}
