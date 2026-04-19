package com.tongyin.application.safetylicense.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 安全许可证响应DTO
 * <p>
 * 用于向前端返回安全许可证的详细信息，包含过期预警等计算字段。
 * 属于应用层（Application Layer）的数据传输对象。
 * </p>
 *
 * @author tongyin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "安全许可证响应")
public class SafetyLicenseResponse {

    /**
     * 安全许可证主键ID
     */
    @Schema(description = "安全许可证ID")
    private Long safetyLicenseId;

    /**
     * 关联公司ID
     */
    @Schema(description = "公司ID")
    private Long companyId;

    /**
     * 许可证编号
     */
    @Schema(description = "许可证编号")
    private String licenseNo;

    /**
     * 发证机关
     */
    @Schema(description = "发证机关")
    private String issueAuthority;

    /**
     * 许可证状态
     */
    @Schema(description = "证书状态")
    private String licenseStatus;

    /**
     * 有效期起始日期
     */
    @Schema(description = "有效期起始日期")
    private LocalDate validFrom;

    /**
     * 有效期截止日期
     */
    @Schema(description = "有效期截止日期")
    private LocalDate validTo;

    /**
     * 许可范围
     */
    @Schema(description = "许可范围")
    private String permitScope;

    /**
     * 是否已过期（基于当前日期与有效期截止日期计算）
     */
    @Schema(description = "是否已过期")
    private Boolean expired;

    /**
     * 是否即将到期（30天内）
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
