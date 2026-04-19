package com.tongyin.application.company.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * 更新公司请求数据传输对象。
 * <p>
 * 用于接收前端提交的公司信息更新请求参数，所有字段均为选填，
 * 仅更新非空字段。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "更新公司请求")
public class UpdateCompanyRequest {
    @Schema(description = "公司全称", example = "浙江建设集团有限公司")
    /** 公司全称 */
    private String companyName;

    @Schema(description = "公司简称", example = "浙江建设")
    /** 公司简称/品牌名 */
    private String shortName;

    @Schema(description = "座机", example = "0571-88888888")
    /** 座机电话 */
    private String landlinePhone;

    @Schema(description = "成立日期", example = "2010-05-18")
    /** 成立日期 */
    private LocalDate establishedDate;

    @Schema(description = "公司类型", example = "有限责任公司")
    /** 公司类型 */
    private String entityType;

    @Schema(description = "所属行业", example = "建筑业")
    /** 所属行业 */
    private String industry;

    @Schema(description = "人员规模", example = "500-1000人")
    /** 人员规模区间 */
    private String employeeRange;

    @Schema(description = "营收规模区间", example = "5-10亿")
    /** 营收规模区间 */
    private String annualRevenue;

    @Schema(description = "公司级别", example = "中国500强")
    /** 公司级别 */
    private String companyRank;

    @Schema(description = "详细地址", example = "浙江省杭州市西湖区文三路100号")
    /** 详细地址 */
    private String address;

    @Schema(description = "省", example = "浙江省")
    /** 省 */
    private String province;

    @Schema(description = "市", example = "杭州市")
    /** 市 */
    private String city;

    @Schema(description = "区", example = "西湖区")
    /** 区 */
    private String district;

    @Schema(description = "描述")
    /** 描述 */
    private String description;
}
