package com.tongyin.domain.company.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 公司聚合根，建筑行业企业的核心领域模型，承载公司基本信息和业务状态。
 * <p>
 * 作为DDD中的聚合根，Company负责维护公司实体的生命周期，包括创建、激活、停用、
 * 软删除以及基本信息和地址的更新。所有状态变更均通过领域方法完成，确保业务规则的封装性。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    /** 公司技术主键，自增生成 */
    private Long companyId;
    /** 公司编码，唯一业务主键，格式为C开头+6位数字（如C000001） */
    private String companyCode;
    /** 公司全称 */
    private String companyName;
    /** 公司简称/品牌名 */
    private String shortName;
    /** 统一社会信用代码 */
    private String unifiedCreditCode;
    /** 座机电话 */
    private String landlinePhone;
    /** 成立日期 */
    private LocalDate establishedDate;
    /** 公司类型：有限责任/股份有限公司等 */
    private String entityType;
    /** 所属行业 */
    private String industry;
    /** 人员规模区间 */
    private String employeeRange;
    /** 营收规模区间 */
    private String annualRevenue;
    /** 公司级别 */
    private String companyRank;
    /** 详细地址 */
    private String address;
    /** 省 */
    private String province;
    /** 市 */
    private String city;
    /** 区 */
    private String district;
    /** 生效标识，Y-生效，N-未生效 */
    private String effectiveFlag;
    /** 创建人 */
    private String createdBy;
    /** 创建时间 */
    private LocalDateTime createDateTime;
    /** 最后更新人 */
    private String lastUpdateBy;
    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;
    /** 描述 */
    private String description;
    /** 软删除标识，Y-已删除，N-未删除 */
    private String deleteFlag;

    /**
     * 判断公司是否处于生效状态且未被删除。
     *
     * @return 如果生效标识为Y且未标记删除则返回true，否则返回false
     */
    public boolean isEffective() {
        return "Y".equals(this.effectiveFlag) && !"Y".equals(this.deleteFlag);
    }

    /**
     * 激活公司，将生效标识置为Y，并记录更新时间。
     */
    public void activate() {
        this.effectiveFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 停用公司，将生效标识置为N，并记录更新时间。
     */
    public void deactivate() {
        this.effectiveFlag = "N";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记公司为已删除（软删除），将删除标识置为Y，并记录更新时间。
     */
    public void markAsDeleted() {
        this.deleteFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新公司基本信息，仅更新非空参数，并自动刷新更新时间。
     *
     * @param companyName   公司全称，为空则不更新
     * @param shortName     公司简称，为空则不更新
     * @param landlinePhone 座机电话，为空则不更新
     * @param entityType    公司类型，为空则不更新
     * @param industry      所属行业，为空则不更新
     * @param employeeRange 人员规模区间，为空则不更新
     * @param annualRevenue 营收规模区间，为空则不更新
     * @param companyRank   公司级别，为空则不更新
     */
    public void updateBasicInfo(String companyName, String shortName, String landlinePhone, 
                                 String entityType, String industry, String employeeRange, 
                                 String annualRevenue, String companyRank) {
        if (companyName != null && !companyName.isBlank()) {
            this.companyName = companyName;
        }
        if (shortName != null && !shortName.isBlank()) {
            this.shortName = shortName;
        }
        if (landlinePhone != null && !landlinePhone.isBlank()) {
            this.landlinePhone = landlinePhone;
        }
        if (entityType != null && !entityType.isBlank()) {
            this.entityType = entityType;
        }
        if (industry != null && !industry.isBlank()) {
            this.industry = industry;
        }
        if (employeeRange != null && !employeeRange.isBlank()) {
            this.employeeRange = employeeRange;
        }
        if (annualRevenue != null && !annualRevenue.isBlank()) {
            this.annualRevenue = annualRevenue;
        }
        if (companyRank != null && !companyRank.isBlank()) {
            this.companyRank = companyRank;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新公司地址信息，仅更新非空参数，并自动刷新更新时间。
     *
     * @param address  详细地址，为空则不更新
     * @param province 省，为空则不更新
     * @param city     市，为空则不更新
     * @param district 区，为空则不更新
     */
    public void updateAddress(String address, String province, String city, String district) {
        if (address != null && !address.isBlank()) {
            this.address = address;
        }
        if (province != null && !province.isBlank()) {
            this.province = province;
        }
        if (city != null && !city.isBlank()) {
            this.city = city;
        }
        if (district != null && !district.isBlank()) {
            this.district = district;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }
}
