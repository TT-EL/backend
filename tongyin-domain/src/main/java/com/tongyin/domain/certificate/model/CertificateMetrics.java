package com.tongyin.domain.certificate.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 证书状态统计值对象。
 * <p>
 * 封装证书各状态的数量统计，用于指标展示。
 * </p>
 * <p>
 * DDD角色：值对象（Value Object），属于证书限界上下文。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CertificateMetrics {

    /**
     * 正常状态证书数量
     */
    private Long normal;

    /**
     * 即将过期证书数量（30天内）
     */
    private Long expiringSoon;

    /**
     * 已过期证书数量
     */
    private Long expired;
}