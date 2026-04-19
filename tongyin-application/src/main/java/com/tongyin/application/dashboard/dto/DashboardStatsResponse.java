package com.tongyin.application.dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "仪表盘统计数据响应")
public class DashboardStatsResponse {

    @Schema(description = "公司总数")
    private Long totalCompanies;

    @Schema(description = "人员总数")
    private Long totalPersonnel;

    @Schema(description = "证书总数")
    private Long totalCertificates;

    @Schema(description = "资质总数")
    private Long totalQualifications;

    @Schema(description = "安全许可证总数")
    private Long totalSafetyLicenses;

    @Schema(description = "即将过期的证书数量（30天内）")
    private Long expiringCertificates;

    @Schema(description = "即将过期的资质数量（30天内）")
    private Long expiringQualifications;

    @Schema(description = "即将过期的安全许可证数量（30天内）")
    private Long expiringSafetyLicenses;
}