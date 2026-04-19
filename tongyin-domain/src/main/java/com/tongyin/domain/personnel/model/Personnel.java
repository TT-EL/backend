package com.tongyin.domain.personnel.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 人员聚合根
 * <p>
 * 描述建筑行业企业中的从业人员信息，是人员限界上下文的核心领域模型。
 * 负责封装人员的身份信息、在职状态、所属公司等核心业务数据，
 * 并提供状态流转、基本信息变更、公司调动等业务行为。
 * </p>
 *
 * <p>DDD角色：聚合根（Aggregate Root）</p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Personnel {
    /**
     * 技术主键，数据库自增ID
     */
    private Long personnelId;

    /**
     * 全局唯一标识UUID，用于跨系统唯一标识一名人员
     */
    private String globalUserId;

    /**
     * 业务主键，由姓名拼音+数字后缀组成，如 li_si_01
     */
    private String businessKey;

    /**
     * 所属公司ID，关联公司聚合根
     */
    private Long companyId;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 身份证号，加密存储
     */
    private String idCardNo;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 入职日期
     */
    private LocalDate entryDate;

    /**
     * 在职状态：在职、离职、兼职、挂证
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
     * 逻辑删除标志：Y-已删除，N-未删除
     */
    private String deleteFlag;

    /**
     * 在职状态常量：在职
     */
    public static final String STATUS_ACTIVE = "在职";

    /**
     * 在职状态常量：离职
     */
    public static final String STATUS_RESIGNED = "离职";

    /**
     * 在职状态常量：兼职
     */
    public static final String STATUS_PART_TIME = "兼职";

    /**
     * 在职状态常量：挂证
     */
    public static final String STATUS_CERTIFICATE_ONLY = "挂证";

    /**
     * 判断人员是否处于在职状态
     *
     * @return 如果状态为在职且未被逻辑删除则返回true，否则返回false
     */
    public boolean isActive() {
        return STATUS_ACTIVE.equals(this.status) && !"Y".equals(this.deleteFlag);
    }

    /**
     * 判断人员是否处于离职状态
     *
     * @return 如果状态为离职则返回true，否则返回false
     */
    public boolean isResigned() {
        return STATUS_RESIGNED.equals(this.status);
    }

    /**
     * 判断人员是否处于兼职状态
     *
     * @return 如果状态为兼职则返回true，否则返回false
     */
    public boolean isPartTime() {
        return STATUS_PART_TIME.equals(this.status);
    }

    /**
     * 判断人员是否处于挂证状态
     *
     * @return 如果状态为挂证则返回true，否则返回false
     */
    public boolean isCertificateOnly() {
        return STATUS_CERTIFICATE_ONLY.equals(this.status);
    }

    /**
     * 办理离职
     * <p>
     * 将人员状态变更为离职，并记录更新时间。
     * 如果人员已处于离职状态则抛出异常。
     * </p>
     *
     * @throws IllegalStateException 如果人员已处于离职状态
     */
    public void resign() {
        if (isResigned()) {
            throw new IllegalStateException("人员已处于离职状态");
        }
        this.status = STATUS_RESIGNED;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 变更人员在职状态
     * <p>
     * 将人员状态切换为指定的新状态，状态值必须为合法的状态常量之一。
     * </p>
     *
     * @param newStatus 新状态值，必须为在职、离职、兼职、挂证之一
     * @throws IllegalArgumentException 如果状态为空或不是合法的状态值
     */
    public void changeStatus(String newStatus) {
        if (newStatus == null || newStatus.isBlank()) {
            throw new IllegalArgumentException("状态不能为空");
        }
        if (!STATUS_ACTIVE.equals(newStatus) && !STATUS_RESIGNED.equals(newStatus) 
            && !STATUS_PART_TIME.equals(newStatus) && !STATUS_CERTIFICATE_ONLY.equals(newStatus)) {
            throw new IllegalArgumentException("无效的人员状态: " + newStatus);
        }
        this.status = newStatus;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 激活人员，将状态设置为在职
     */
    public void activate() {
        this.status = STATUS_ACTIVE;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 逻辑删除人员，将删除标志设置为Y
     */
    public void markAsDeleted() {
        this.deleteFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新人员基本信息
     * <p>
     * 仅更新非空字段，空值字段将被忽略不更新。
     * </p>
     *
     * @param realName   真实姓名，为空则不更新
     * @param mobile     手机号，为空则不更新
     * @param idCardNo   身份证号，为空则不更新
     * @param entryDate  入职日期，为空则不更新
     */
    public void updateBasicInfo(String realName, String mobile, String idCardNo, LocalDate entryDate) {
        if (realName != null && !realName.isBlank()) {
            this.realName = realName;
        }
        if (mobile != null && !mobile.isBlank()) {
            this.mobile = mobile;
        }
        if (idCardNo != null && !idCardNo.isBlank()) {
            this.idCardNo = idCardNo;
        }
        if (entryDate != null) {
            this.entryDate = entryDate;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将人员调动到指定公司
     *
     * @param newCompanyId 目标公司ID
     * @throws IllegalArgumentException 如果公司ID为空
     */
    public void transferToCompany(Long newCompanyId) {
        if (newCompanyId == null) {
            throw new IllegalArgumentException("公司ID不能为空");
        }
        this.companyId = newCompanyId;
        this.lastUpdateDateTime = LocalDateTime.now();
    }
}
