package com.tongyin.domain.todo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 待办事项聚合根，描述用户待办事项的核心领域模型。
 * <p>
 * 在DDD中作为待办事项限界上下文的核心聚合根，封装了待办的基本属性、
 * 状态常量定义以及状态流转行为。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Todo {

    /** 技术主键，自增生成 */
    private Long todoId;

    /** 用户ID */
    private Long userId;

    /** 待办标题 */
    private String title;

    /** 待办描述 */
    private String description;

    /** 分类：certificate/qualification/safetyLicense/personnel/system */
    private String category;

    /** 优先级：urgent/high/medium/low */
    private String priority;

    /** 截止日期 */
    private LocalDateTime dueDate;

    /** 跳转链接 */
    private String link;

    /** 是否已完成 */
    private Boolean isCompleted;

    /** 完成时间 */
    private LocalDateTime completedAt;

    /** 创建时间 */
    private LocalDateTime createDateTime;

    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;

    /** 分类常量：证书 */
    public static final String CATEGORY_CERTIFICATE = "certificate";

    /** 分类常量：资质 */
    public static final String CATEGORY_QUALIFICATION = "qualification";

    /** 分类常量：安全许可 */
    public static final String CATEGORY_SAFETY_LICENSE = "safetyLicense";

    /** 分类常量：人员 */
    public static final String CATEGORY_PERSONNEL = "personnel";

    /** 分类常量：系统 */
    public static final String CATEGORY_SYSTEM = "system";

    /** 优先级常量：紧急 */
    public static final String PRIORITY_URGENT = "urgent";

    /** 优先级常量：高 */
    public static final String PRIORITY_HIGH = "high";

    /** 优先级常量：中 */
    public static final String PRIORITY_MEDIUM = "medium";

    /** 优先级常量：低 */
    public static final String PRIORITY_LOW = "low";

    /**
     * 判断待办是否已完成。
     *
     * @return 如果已完成则返回 true，否则返回 false
     */
    public boolean isCompleted() {
        return Boolean.TRUE.equals(this.isCompleted);
    }

    /**
     * 判断待办是否已过期。
     *
     * @return 如果截止日期早于当前时间则返回 true，否则返回 false
     */
    public boolean isOverdue() {
        return this.dueDate != null && LocalDateTime.now().isAfter(this.dueDate);
    }

    /**
     * 判断待办是否即将到期（7天内）。
     *
     * @return 如果截止日期在7天内则返回 true，否则返回 false
     */
    public boolean isDueSoon() {
        if (this.dueDate == null) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime sevenDaysLater = now.plusDays(7);
        return this.dueDate.isAfter(now) && this.dueDate.isBefore(sevenDaysLater);
    }

    /**
     * 更新待办基本信息。
     *
     * @param title       新标题
     * @param description 新描述
     * @param category    新分类
     * @param priority    新优先级
     * @param dueDate     新截止日期
     * @param link        新链接
     */
    public void updateBasicInfo(String title, String description, String category,
                                  String priority, LocalDateTime dueDate, String link) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }
        if (description != null) {
            this.description = description;
        }
        if (category != null && !category.isBlank()) {
            this.category = category;
        }
        if (priority != null && !priority.isBlank()) {
            this.priority = priority;
        }
        if (dueDate != null) {
            this.dueDate = dueDate;
        }
        if (link != null && !link.isBlank()) {
            this.link = link;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记为已完成。
     */
    public void markAsCompleted() {
        this.isCompleted = true;
        this.completedAt = LocalDateTime.now();
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记为未完成。
     */
    public void markAsUncompleted() {
        this.isCompleted = false;
        this.completedAt = null;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 判断待办是否属于指定用户。
     *
     * @param userId 待判定的用户ID
     * @return 如果当前待办的用户ID与参数匹配则返回 true，否则返回 false
     */
    public boolean belongsToUser(Long userId) {
        return this.userId != null && this.userId.equals(userId);
    }
}