package com.tongyin.application.certificate.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "证书状态统计响应")
public class CertificateMetricsResponse {

    @Schema(description = "正常状态证书数量")
    private Long normal;

    @Schema(description = "即将过期证书数量")
    private Long expiringSoon;

    @Schema(description = "已过期证书数量")
    private Long expired;
}