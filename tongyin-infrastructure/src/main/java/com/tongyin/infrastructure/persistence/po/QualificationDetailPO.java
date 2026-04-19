package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 资质明细持久化对象（PO）
 * <p>
 * 对应数据库表 ty_qualification_detail_t，使用MyBatis-Plus进行持久化映射。
 * 属于DDD基础设施层，与数据库表结构一一对应，不包含业务逻辑。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_qualification_detail_t")
public class QualificationDetailPO {
    /** 资质明细ID，主键自增 */
    @TableId(value = "qualification_detail_id", type = IdType.AUTO)
    private Long qualificationDetailId;

    /** 关联的资质证书ID */
    private Long qualificationId;

    /** 资质序列编码 */
    private String seqCode;

    /** 资质级别编码 */
    private String levelCode;

    /** 资质类别/专业 */
    private String specCode;

    /** 是否为主项 */
    private String isPrimary;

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

    /** 逻辑删除标志，Y-已删除，N-未删除 */
    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}
