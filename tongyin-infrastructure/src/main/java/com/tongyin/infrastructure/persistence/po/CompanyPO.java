package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 公司持久化对象，映射数据库表ty_company_t。
 * <p>
 * 作为基础设施层的数据模型，与数据库表结构一一对应。
 * 通过CompanyConverter与领域模型Company进行双向转换。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_company_t")
public class CompanyPO {
    /** 公司技术主键，自增 */
    @TableId(value = "company_id", type = IdType.AUTO)
    private Long companyId;

    /** 公司编码，唯一业务主键 */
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

    /** 公司类型 */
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

    /** 创建时间，插入时自动填充 */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createDateTime;

    /** 最后更新人 */
    private String lastUpdateBy;

    /** 最后更新时间，插入和更新时自动填充 */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime lastUpdateDateTime;

    /** 描述 */
    private String description;

    /** 软删除标识，Y-已删除，N-未删除 */
    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}
