package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 证书持久化对象（Persistent Object）。
 * <p>
 * 对应数据库表 ty_certificate_t，是证书聚合根在基础设施层的持久化映射。
 * 通过MyBatis-Plus注解定义表名、主键策略、字段填充和逻辑删除等ORM映射规则。
 * </p>
 * <p>
 * DDD角色：持久化对象（PO），属于基础设施层的anticorruption层，
 * 与领域模型（Certificate）通过CertificateConverter进行双向转换。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_certificate_t")
public class CertificatePO {

    /**
     * 技术主键，数据库自增ID
     */
    @TableId(value = "certificate_id", type = IdType.AUTO)
    private Long certificateId;

    /**
     * 证书唯一标识UUID
     */
    private String certId;

    /**
     * 关联人员全局ID
     */
    private String globalUserId;

    /**
     * 证书大类：注册类、职称类、岗位类、特种作业类
     */
    private String certType;

    /**
     * 证书名称
     */
    private String certName;

    /**
     * 证书编号/注册号
     */
    private String certNo;

    /**
     * 注册专业
     */
    private String major;

    /**
     * 发证机关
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
     * 逻辑删除标志：N-未删除，Y-已删除，插入时自动填充
     */
    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}
