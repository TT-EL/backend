package com.tongyin.domain.safetylicense.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 安全生产许可证聚合根
 * <p>
 * 描述建筑施工企业的安全生产许可证信息，是安全许可证领域的核心领域模型。
 * 封装许可证的生命周期管理逻辑，包括状态流转、到期检测、基本信息更新等业务规则。
 * 许可证状态包括：正常、延期中、被吊销、已过期。
 * </p>
 *
 * @author tongyin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SafetyLicense {

    /**
     * 技术主键，唯一标识一条许可证记录
     */
    private Long safetyLicenseId;

    /**
     * 关联公司ID，指向该许可证所属的建筑施工企业
     */
    private Long companyId;

    /**
     * 许可证编号，业务唯一标识，如"(浙)安许证字〔2023〕000001"
     */
    private String licenseNo;

    /**
     * 发证机关，如"浙江省住房和城乡建设厅"
     */
    private String issueAuthority;

    /**
     * 许可证状态，取值范围：正常、延期中、被吊销、已过期
     */
    private String licenseStatus;

    /**
     * 有效期起始日期
     */
    private LocalDate validFrom;

    /**
     * 有效期截止日期
     */
    private LocalDate validTo;

    /**
     * 许许可范围，默认值为"建筑施工"
     */
    private String permitScope;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间
     */
    private LocalDateTime createDateTime;

    /**
     * 最后更新人
     */
    private String lastUpdateBy;

    /**
     * 最后更新时间
     */
    private LocalDateTime lastUpdateDateTime;

    /**
     * 描述信息
     */
    private String description;

    /**
     * 逻辑删除标志，"Y"表示已删除，"N"表示未删除
     */
    private String deleteFlag;

    /**
     * 判断许可证是否已过期
     * <p>
     * 基于有效期截止日期与当前日期比较，若截止日期早于当前日期则视为已过期。
     * 若截止日期为null则默认未过期。
     * </p>
     *
     * @return true表示已过期，false表示未过期
     */
    public boolean isExpired() {
        if (validTo == null) {
            return false;
        }
        return validTo.isBefore(LocalDate.now());
    }

    /**
     * 判断许可证是否即将到期
     * <p>
     * 在指定天数内（从当前日期起算）即将到期的许可证视为即将到期。
     * 若截止日期为null则默认非即将到期。
     * </p>
     *
     * @param days 预警天数阈值，即距离到期还有多少天时开始预警
     * @return true表示即将到期，false表示不即将到期
     */
    public boolean isExpiringSoon(int days) {
        if (validTo == null) {
            return false;
        }
        LocalDate threshold = LocalDate.now().plusDays(days);
        return !validTo.isAfter(threshold);
    }

    /**
     * 判断许可证是否处于正常状态
     * <p>
     * 许可证状态为"正常"且未被逻辑删除时返回true。
     * </p>
     *
     * @return true表示正常状态，false表示非正常状态
     */
    public boolean isNormal() {
        return "正常".equals(this.licenseStatus) && !"Y".equals(this.deleteFlag);
    }

    /**
     * 更新许可证状态为指定状态
     * <p>
     * 仅当新状态不为null且不为空白字符串时才执行更新。
     * 同时更新最后修改时间。
     * </p>
     *
     * @param newStatus 新的许可证状态值
     */
    public void updateLicenseStatus(String newStatus) {
        if (newStatus != null && !newStatus.isBlank()) {
            this.licenseStatus = newStatus;
            this.lastUpdateDateTime = LocalDateTime.now();
        }
    }

    /**
     * 将许可证标记为"已过期"状态
     */
    public void markAsExpired() {
        this.licenseStatus = "已过期";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将许可证标记为"被吊销"状态
     */
    public void markAsRevoked() {
        this.licenseStatus = "被吊销";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将许可证标记为"延期中"状态
     */
    public void markAsExtending() {
        this.licenseStatus = "延期中";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将许可证标记为"正常"状态
     */
    public void markAsNormal() {
        this.licenseStatus = "正常";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将许可证标记为已删除（逻辑删除）
     * <p>
     * 设置deleteFlag为"Y"，同时更新最后修改时间。
     * </p>
     */
    public void markAsDeleted() {
        this.deleteFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新许可证的基本信息
     * <p>
     * 仅更新非null且非空的字段值，许可证编号和许可范围不允许设为空字符串。
     * 同时更新最后修改时间。
     * </p>
     *
     * @param licenseNo     许可证编号，不为null且不为空时更新
     * @param issueAuthority 发证机关，不为null时更新
     * @param validFrom     有效期起始日期，不为null时更新
     * @param validTo       有效期截止日期，不为null时更新
     * @param permitScope   许可范围，不为null且不为空时更新
     */
    public void updateBasicInfo(String licenseNo, String issueAuthority,
                                 LocalDate validFrom, LocalDate validTo,
                                 String permitScope) {
        if (licenseNo != null && !licenseNo.isBlank()) {
            this.licenseNo = licenseNo;
        }
        if (issueAuthority != null) {
            this.issueAuthority = issueAuthority;
        }
        if (validFrom != null) {
            this.validFrom = validFrom;
        }
        if (validTo != null) {
            this.validTo = validTo;
        }
        if (permitScope != null && !permitScope.isBlank()) {
            this.permitScope = permitScope;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 检查并更新过期状态
     * <p>
     * 若许可证已过期且当前处于正常状态，则自动将状态更新为"已过期"。
     * 通常在更新许可证信息后调用，确保过期状态与有效期一致。
     * </p>
     */
    public void checkAndUpdateExpiration() {
        if (isExpired() && isNormal()) {
            markAsExpired();
        }
    }
}
