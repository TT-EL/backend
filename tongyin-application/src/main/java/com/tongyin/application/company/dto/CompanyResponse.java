package com.tongyin.application.company.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 公司信息响应数据传输对象。
 * <p>
 * 用于向前端返回公司详细信息，包含公司基本属性、地址信息及审计字段。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "公司响应")
public class CompanyResponse {
    @Schema(description = "公司ID")
    /** 公司技术主键 */
    private Long companyId;

    @Schema(description = "公司编码")
    /** 公司编码，唯一业务主键 */
    private String companyCode;

    @Schema(description = "公司全称")
    /** 公司全称 */
    private String companyName;

    @Schema(description = "公司简称")
    /** 公司简称/品牌名 */
    private String shortName;

    @Schema(description = "统一信用代码")
    /** 统一社会信用代码 */
    private String unifiedCreditCode;

    @Schema(description = "座机")
    /** 座机电话 */
    private String landlinePhone;

    @Schema(description = "成立日期")
    /** 成立日期 */
    private LocalDate establishedDate;

    @Schema(description = "公司类型")
    /** 公司类型 */
    private String entityType;

    @Schema(description = "所属行业")
    /** 所属行业 */
    private String industry;

    @Schema(description = "人员规模")
    /** 人员规模区间 */
    private String employeeRange;

    @Schema(description = "营收规模区间")
    /** 营收规模区间 */
    private String annualRevenue;

    @Schema(description = "公司级别")
    /** 公司级别 */
    private String companyRank;

    @Schema(description = "详细地址")
    /** 详细地址 */
    private String address;

    @Schema(description = "省")
    /** 省 */
    private String province;

    @Schema(description = "市")
    /** 市 */
    private String city;

    @Schema(description = "区")
    /** 区 */
    private String district;

    @Schema(description = "生效标识")
    /** 生效标识，Y-生效，N-未生效 */
    private String effectiveFlag;

    @Schema(description = "创建人")
    /** 创建人 */
    private String createdBy;

    @Schema(description = "创建时间")
    /** 创建时间 */
    private LocalDateTime createDateTime;

    @Schema(description = "更新人")
    /** 最后更新人 */
    private String lastUpdateBy;

    @Schema(description = "更新时间")
    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;

    @Schema(description = "描述")
    /** 描述 */
    private String description;
}
