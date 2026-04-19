package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 资质持久化对象，映射数据库表 ty_qualification_t。
 * <p>
 * 作为基础设施层的数据模型，与MyBatis-Plus配合完成资质数据的持久化操作。
 * 通过 QualificationConverter 与领域模型 Qualification 进行相互转换。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_qualification_t")
public class QualificationPO {

    /** 资质主键ID，自增 */
    @TableId(value = "qualification_id", type = IdType.AUTO)
    private Long qualificationId;

    /** 关联公司ID */
    private Long companyId;

    /** 证书编号 */
    private String certNo;

    /** 资质范围 */
    private String certScope;

    /** 发证机关 */
    private String issueAuthority;

    /** 有效期起始日期 */
    private LocalDate validFrom;

    /** 有效期截止日期 */
    private LocalDate validTo;

    /** 证书状态 */
    private String certStatus;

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

    /** 描述信息 */
    private String description;

    /** 逻辑删除标记，Y-已删除，N-未删除 */
    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}
