package com.tongyin.domain.certificate.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 证书聚合根。
 * <p>
 * 描述建筑行业从业人员持有的各类执业证书信息，包括注册类、职称类、岗位类、特种作业类等。
 * 作为证书限界上下文的核心聚合根，封装证书生命周期内的状态流转（正常→延续中→注销/被扣证）
 * 及基本信息的更新逻辑。
 * </p>
 * <p>
 * DDD角色：聚合根（Aggregate Root），属于证书限界上下文（Certificate Bounded Context）。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Certificate {

    /**
     * 技术主键，数据库自增ID
     */
    private Long certificateId;

    /**
     * 证书唯一标识UUID，用于业务层唯一标识一张证书
     */
    private String certId;

    /**
     * 关联人员全局ID，指向持证人员的唯一标识
     */
    private String globalUserId;

    /**
     * 证书大类：注册类、职称类、岗位类、特种作业类
     */
    private String certType;

    /**
     * 证书名称，如一级建造师、高级工程师等
     */
    private String certName;

    /**
     * 证书编号/注册号
     */
    private String certNo;

    /**
     * 注册专业，如建筑工程、市政公用工程等
     */
    private String major;

    /**
     * 发证机关，如住建部、省人社厅等
     */
    private String issueAuthority;

    /**
     * 发证日期
     */
    private LocalDate issueDate;

    /**
     * 有效期至
     */
    private LocalDate expireDate;

    /**
     * 证书状态：正常、延续中、注销、被扣证
     */
    private String status;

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
     * 逻辑删除标志：N-未删除，Y-已删除
     */
    private String deleteFlag;

    /**
     * 判断证书是否已过期。
     * <p>
     * 当有效期不为空且当前日期已超过有效期时，视为已过期。
     * </p>
     *
     * @return 如果证书已过期返回true，否则返回false
     */
    public boolean isExpired() {
        return this.expireDate != null && LocalDate.now().isAfter(this.expireDate);
    }

    /**
     * 判断证书是否处于正常状态。
     * <p>
     * 证书状态为"正常"且未被逻辑删除时，视为正常状态。
     * </p>
     *
     * @return 如果证书状态正常返回true，否则返回false
     */
    public boolean isNormal() {
        return "正常".equals(this.status) && !"Y".equals(this.deleteFlag);
    }

    /**
     * 判断证书是否即将过期。
     * <p>
     * 在指定天数内即将到期但尚未过期的证书视为即将过期，用于到期预警提醒。
     * </p>
     *
     * @param days 距离到期日的天数阈值
     * @return 如果证书在指定天数内即将过期返回true，否则返回false
     */
    public boolean isExpiringSoon(int days) {
        if (this.expireDate == null) {
            return false;
        }
        LocalDate threshold = LocalDate.now().plusDays(days);
        return !this.expireDate.isAfter(threshold) && !isExpired();
    }

    /**
     * 续期证书。
     * <p>
     * 将证书状态恢复为"正常"，并设置新的有效期。适用于证书续期审批通过后的操作。
     * </p>
     *
     * @param newExpireDate 新的有效期截止日期
     */
    public void renew(LocalDate newExpireDate) {
        this.status = "正常";
        this.expireDate = newExpireDate;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 开始续期流程。
     * <p>
     * 将证书状态变更为"延续中"，表示持证人员已提交续期申请正在审核中。
     * </p>
     */
    public void startRenewal() {
        this.status = "延续中";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 注销证书。
     * <p>
     * 将证书状态变更为"注销"，表示证书已被正式注销，不再有效。
     * </p>
     */
    public void revoke() {
        this.status = "注销";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记证书为被扣证状态。
     * <p>
     * 将证书状态变更为"被扣证"，通常因违规操作被主管部门暂扣。
     * </p>
     */
    public void markAsConfiscated() {
        this.status = "被扣证";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 逻辑删除证书。
     * <p>
     * 将deleteFlag标记为"Y"，实现软删除而非物理删除。
     * </p>
     */
    public void markAsDeleted() {
        this.deleteFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新证书基本信息。
     * <p>
     * 仅更新非空字段，空值字段将被忽略，保持原有值不变。
     * 适用于证书信息变更场景，如证书名称、编号、专业等基础信息的修正。
     * </p>
     *
     * @param certName       证书名称，为null或空白则不更新
     * @param certNo         证书编号/注册号，为null或空白则不更新
     * @param major          注册专业，为null或空白则不更新
     * @param issueAuthority 发证机关，为null或空白则不更新
     * @param issueDate      发证日期，为null则不更新
     * @param expireDate     有效期至，为null则不更新
     */
    public void updateBasicInfo(String certName, String certNo, String major,
                                 String issueAuthority, LocalDate issueDate,
                                 LocalDate expireDate) {
        if (certName != null && !certName.isBlank()) {
            this.certName = certName;
        }
        if (certNo != null && !certNo.isBlank()) {
            this.certNo = certNo;
        }
        if (major != null && !major.isBlank()) {
            this.major = major;
        }
        if (issueAuthority != null && !issueAuthority.isBlank()) {
            this.issueAuthority = issueAuthority;
        }
        if (issueDate != null) {
            this.issueDate = issueDate;
        }
        if (expireDate != null) {
            this.expireDate = expireDate;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }
}
