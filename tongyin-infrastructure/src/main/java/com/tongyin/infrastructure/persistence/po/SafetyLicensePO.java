package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 安全许可证持久化对象（Persistent Object）
 * <p>
 * 与数据库表 ty_safety_license_t 直接映射，属于基础设施层（Infrastructure Layer）。
 * 用于与MyBatis-Plus框架配合完成数据库读写操作，与领域模型解耦。
 * </p>
 *
 * @author tongyin
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_safety_license_t")
public class SafetyLicensePO {

    /**
     * 技术主键，自增生成
     */
    @TableId(value = "safety_license_id", type = IdType.AUTO)
    private Long safetyLicenseId;

    /**
     * 关联公司ID
     */
    private Long companyId;

    /**
     * 许可证编号，业务唯一标识
     */
    private String licenseNo;

    /**
     * 发证机关
     */
    private String issueAuthority;

    /**
     * 许可证状态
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
     * 许可范围
     */
    private String permitScope;

    /**
     * 创建人
     */
    private String createdBy;

    /**
     * 创建时间，插入时自动填充
     */
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createDateTime;

    /**
     * 最后更新人
     */
    private String lastUpdateBy;

    /**
     * 最后更新时间，插入和更新时自动填充
     */
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime lastUpdateDateTime;

    /**
     * 描述信息
     */
    private String description;

    /**
     * 逻辑删除标志，Y-已删除，N-未删除
     */
    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}
