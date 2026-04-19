package com.tongyin.domain.announcement.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 公告聚合根，描述系统公告的核心领域模型。
 * <p>
 * 在DDD中作为公告限界上下文的核心聚合根，封装了公告的基本属性、
 * 状态常量定义以及状态流转行为。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Announcement {

    /** 技术主键，自增生成 */
    private Long announcementId;

    /** 公告标题 */
    private String title;

    /** 公告内容 */
    private String content;

    /** 公告类型：info/warning/success/danger */
    private String type;

    /** 发布人 */
    private String publisher;

    /** 发布时间 */
    private LocalDateTime publishTime;

    /** 是否置顶 */
    private Boolean isTop;

    /** 状态：published/draft */
    private String status;

    /** 创建时间 */
    private LocalDateTime createDateTime;

    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;

    /** 公告类型常量：普通 */
    public static final String TYPE_INFO = "info";

    /** 公告类型常量：警告 */
    public static final String TYPE_WARNING = "warning";

    /** 公告类型常量：成功 */
    public static final String TYPE_SUCCESS = "success";

    /** 公告类型常量：紧急 */
    public static final String TYPE_DANGER = "danger";

    /** 状态常量：已发布 */
    public static final String STATUS_PUBLISHED = "published";

    /** 状态常量：草稿 */
    public static final String STATUS_DRAFT = "draft";

    /**
     * 判断公告是否已发布。
     *
     * @return 如果已发布则返回 true，否则返回 false
     */
    public boolean isPublished() {
        return STATUS_PUBLISHED.equals(this.status);
    }

    /**
     * 判断公告是否置顶。
     *
     * @return 如果置顶则返回 true，否则返回 false
     */
    public boolean isTop() {
        return Boolean.TRUE.equals(this.isTop);
    }

    /**
     * 更新公告基本信息。
     *
     * @param title    新标题
     * @param content  新内容
     * @param type     新类型
     * @param isTop    是否置顶
     */
    public void updateBasicInfo(String title, String content, String type, Boolean isTop) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }
        if (content != null) {
            this.content = content;
        }
        if (type != null && !type.isBlank()) {
            this.type = type;
        }
        if (isTop != null) {
            this.isTop = isTop;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 发布公告。
     */
    public void publish() {
        this.status = STATUS_PUBLISHED;
        this.publishTime = LocalDateTime.now();
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 设为草稿状态。
     */
    public void unpublish() {
        this.status = STATUS_DRAFT;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 置顶公告。
     */
    public void setTop() {
        this.isTop = true;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 取消置顶。
     */
    public void unsetTop() {
        this.isTop = false;
        this.lastUpdateDateTime = LocalDateTime.now();
    }
}