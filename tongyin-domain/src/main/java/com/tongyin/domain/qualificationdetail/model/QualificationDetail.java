package com.tongyin.domain.qualificationdetail.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 资质明细实体
 * <p>
 * 描述建筑资质证书中的具体资质项，包含序列、级别、专业等维度信息。
 * 属于DDD领域模型层，封装资质明细的核心业务规则与状态变更行为。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QualificationDetail {
    /** 技术主键，唯一标识一条资质明细记录 */
    private Long qualificationDetailId;
    /** 关联的资质证书ID */
    private Long qualificationId;
    /** 资质序列：A-施工总承包、B-专业承包、C-施工劳务 */
    private String seqCode;
    /** 资质级别：0-特级、1-一级、2-二级、3-三级 */
    private String levelCode;
    /** 资质类别/专业 */
    private String specCode;
    /** 是否为主项：Y-是、N-否 */
    private String isPrimary;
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
    /** 逻辑删除标志：Y-已删除、N-未删除 */
    private String deleteFlag;

    /**
     * 判断当前资质明细是否为主项
     *
     * @return 如果主项标志为"Y"则返回true，否则返回false
     */
    public boolean isPrimary() {
        return "Y".equals(this.isPrimary);
    }

    /**
     * 判断当前资质明细是否已被逻辑删除
     *
     * @return 如果删除标志为"Y"则返回true，否则返回false
     */
    public boolean isDeleted() {
        return "Y".equals(this.deleteFlag);
    }

    /**
     * 将当前资质明细设置为主项
     * <p>
     * 同时更新最后修改时间
     * </p>
     */
    public void setAsPrimary() {
        this.isPrimary = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将当前资质明细设置为非主项
     * <p>
     * 同时更新最后修改时间
     * </p>
     */
    public void setAsNonPrimary() {
        this.isPrimary = "N";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 将当前资质明细标记为已删除
     * <p>
     * 执行逻辑删除，将deleteFlag置为"Y"，同时更新最后修改时间
     * </p>
     */
    public void markAsDeleted() {
        this.deleteFlag = "Y";
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新资质明细的序列、级别、专业和主项信息
     * <p>
     * 仅更新非空参数，空值参数将被忽略。同时更新最后修改时间。
     * </p>
     *
     * @param seqCode   新的资质序列，为null或空则不更新
     * @param levelCode 新的资质级别，为null则不更新
     * @param specCode  新的资质类别/专业，为null则不更新
     * @param isPrimary 新的主项标志，为null或空则不更新
     */
    public void updateDetail(String seqCode, String levelCode, String specCode, String isPrimary) {
        if (seqCode != null && !seqCode.isBlank()) {
            this.seqCode = seqCode;
        }
        if (levelCode != null) {
            this.levelCode = levelCode;
        }
        if (specCode != null) {
            this.specCode = specCode;
        }
        if (isPrimary != null && !isPrimary.isBlank()) {
            this.isPrimary = isPrimary;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 获取资质序列的中文描述
     *
     * @return 序列描述文字，如"施工总承包"、"专业承包"、"施工劳务"；seqCode为null时返回null
     */
    public String getSeqCodeDescription() {
        if (seqCode == null) return null;
        return switch (seqCode) {
            case "A" -> "施工总承包";
            case "B" -> "专业承包";
            case "C" -> "施工劳务";
            default -> seqCode;
        };
    }

    /**
     * 获取资质级别的中文描述
     *
     * @return 级别描述文字，如"特级"、"一级"、"二级"、"三级"；levelCode为null时返回null
     */
    public String getLevelCodeDescription() {
        if (levelCode == null) return null;
        return switch (levelCode) {
            case "0" -> "特级";
            case "1" -> "一级";
            case "2" -> "二级";
            case "3" -> "三级";
            default -> levelCode;
        };
    }
}
