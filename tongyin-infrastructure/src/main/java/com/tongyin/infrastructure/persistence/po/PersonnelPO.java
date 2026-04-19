package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 人员持久化对象
 * <p>
 * 与数据库表 ty_personnel_t 直接映射的持久化对象（PO），
 * 用于MyBatis-Plus进行数据库读写操作。
 * </p>
 *
 * <p>DDD角色：持久化对象（Persistent Object），属于基础设施层</p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_personnel_t")
public class PersonnelPO {
    /**
     * 技术主键，数据库自增ID
     */
    @TableId(value = "personnel_id", type = IdType.AUTO)
    private Long personnelId;

    /**
     * 全局唯一标识UUID
     */
    private String globalUserId;

    /**
     * 业务主键，如 li_si_01
     */
    private String businessKey;

    /**
     * 所属公司ID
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
     * 逻辑删除标志：Y-已删除，N-未删除，插入时自动填充
     */
    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}
