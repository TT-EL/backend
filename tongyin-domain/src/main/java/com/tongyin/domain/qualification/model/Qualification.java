package com.tongyin.domain.qualification.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 建筑资质聚合根，描述企业持有的建筑施工资质证书信息。
 * <p>
 * 在DDD中作为资质限界上下文的核心聚合根，封装了资质证书的基本属性、
 * 状态常量定义以及状态流转行为。所有资质状态的变更均通过本聚合根提供的方法完成，
 * 以保证业务规则的一致性。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Qualification {

    /** 技术主键，自增生成 */
    private Long qualificationId;

    /** 关联公司ID，标识资质所属企业 */
    private Long companyId;

    /** 证书编号，全局唯一标识 */
    private String certNo;

    /** 资质范围，描述资质覆盖的施工类别和等级 */
    private String certScope;

    /** 发证机关，签发该资质证书的政府主管部门 */
    private String issueAuthority;

    /** 有效期起始日期 */
    private LocalDate validFrom;

    /** 有效期截止日期 */
    private LocalDate validTo;

    /** 证书状态，取值为 STATUS_NORMAL / STATUS_EXPIRED / STATUS_CHANGING / STATUS_CANCELLED */
    private String certStatus;

    /** 创建人 */
    private String createdBy;

    /** 创建时间 */
    private LocalDateTime createDateTime;

    /** 最后更新人 */
    private String lastUpdateBy;

    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;

    /** 描述信息 */
    private String description;

    /** 逻辑删除标记，Y-已删除，N-未删除 */
    private String deleteFlag;

    /** 证书状态常量：正常 */
    public static final String STATUS_NORMAL = "正常";

    /** 证书状态常量：已逾期 */
    public static final String STATUS_EXPIRED = "已逾期";

    /** 证书状态常量：变更中 */
    public static final String STATUS_CHANGING = "变更中";

    /** 证书状态常量：注销 */
    public static final String STATUS_CANCELLED = "注销";

    /**
     * 判断资质证书是否已过期。
     *
     * @return 如果有效期截止日期早于当前日期则返回 true，否则返回 false
     */
    public boolean isExpired() {
        return this.validTo != null && LocalDate.now().isAfter(this.validTo);
    }

    /**
     * 判断资质证书是否处于正常状态。
     * 正常状态需同时满足：证书状态为"正常"且未被逻辑删除。
     *
     * @return 状态为正常且未删除时返回 true，否则返回 false
     */
    public boolean isNormal() {
        return STATUS_NORMAL.equals(this.certStatus) && !"Y".equals(this.deleteFlag);
    }

    /**
     * 判断资质证书是否有效。
     * 有效需同时满足：未被逻辑删除且未过期。
     *
     * @return 未删除且未过期时返回 true，否则返回 false
     */
    public boolean isValid() {
        return !"Y".equals(this.deleteFlag) && !isExpired();
    }

    /**
     * 更新证书状态为指定的新状态。
     * 仅当新状态非空且非空白时才执行更新，同时刷新最后更新时间。
     *
     * @param newStatus 目标证书状态
     */
    public void updateCertStatus(String newStatus) {
        if (newStatus != null && !newStatus.isBlank()) {
            this.certStatus = newStatus;
            this.lastUpdateDateTime = LocalDateTime.now();
        }
    }

    /**
     * 将证书状态标记为"已逾期"。
     */
    public void markAsExpired() {
        this.certStatus = STATUS_EXPIRED;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将证书状态标记为"注销"。
     */
    public void markAsCancelled() {
        this.certStatus = STATUS_CANCELLED;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将证书状态标记为"变更中"，表示资质正在进行变更流程。
     */
    public void startChange() {
        this.certStatus = STATUS_CHANGING;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 完成变更流程，将证书状态恢复为"正常"。
     */
    public void completeChange() {
        this.certStatus = STATUS_NORMAL;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 逻辑删除，将删除标记设置为"Y"。
     */
    public void markAsDeleted() {
        this.deleteFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新资质证书的基本信息。
     * 仅更新非空参数，若更新有效期后已过期则自动将状态标记为"已逾期"。
     *
     * @param certScope      新的资质范围，为 null 则不更新
     * @param issueAuthority  新的发证机关，为 null 则不更新
     * @param validFrom       新的有效期起始日期，为 null 则不更新
     * @param validTo         新的有效期截止日期，为 null 则不更新
     */
    public void updateBasicInfo(String certScope, String issueAuthority, 
                                 LocalDate validFrom, LocalDate validTo) {
        if (certScope != null && !certScope.isBlank()) {
            this.certScope = certScope;
        }
        if (issueAuthority != null && !issueAuthority.isBlank()) {
            this.issueAuthority = issueAuthority;
        }
        if (validFrom != null) {
            this.validFrom = validFrom;
        }
        if (validTo != null) {
            this.validTo = validTo;
            if (isExpired()) {
                this.certStatus = STATUS_EXPIRED;
            }
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 判断当前资质是否属于指定公司。
     *
     * @param companyId 待判定的公司ID
     * @return 如果当前资质关联的公司ID与参数匹配则返回 true，否则返回 false
     */
    public boolean belongsToCompany(Long companyId) {
        return this.companyId != null && this.companyId.equals(companyId);
    }
}
