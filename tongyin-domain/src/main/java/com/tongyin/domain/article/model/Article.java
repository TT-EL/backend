package com.tongyin.domain.article.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 资讯聚合根，描述资讯文章的核心领域模型。
 * <p>
 * 在DDD中作为资讯限界上下文的核心聚合根，封装了资讯文章的基本属性、
 * 状态常量定义以及状态流转行为。所有资讯状态的变更均通过本聚合根提供的方法完成，
 * 以保证业务规则的一致性。
 * </p>
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Article {

    /** 技术主键，自增生成 */
    private Long articleId;

    /** 文章标题 */
    private String title;

    /** 文章URL，全局唯一标识 */
    private String url;

    /** 文章摘要 */
    private String summary;

    /** 发布时间 */
    private LocalDateTime publishDate;

    /** 来源 */
    private String source;

    /** 分类 */
    private String category;

    /** 作者 */
    private String author;

    /** 文章内容 */
    private String content;

    /** 是否已爬取 */
    private Boolean isCrawled;

    /** 创建时间 */
    private LocalDateTime createDateTime;

    /** 最后更新时间 */
    private LocalDateTime lastUpdateDateTime;

    /** 爬取状态常量：已爬取 */
    public static final Boolean CRAWLED_YES = true;

    /** 爬取状态常量：未爬取 */
    public static final Boolean CRAWLED_NO = false;

    /**
     * 判断资讯是否已爬取。
     *
     * @return 如果已爬取则返回 true，否则返回 false
     */
    public boolean isCrawled() {
        return Boolean.TRUE.equals(this.isCrawled);
    }

    /**
     * 判断资讯是否有内容。
     *
     * @return 如果内容不为空则返回 true，否则返回 false
     */
    public boolean hasContent() {
        return this.content != null && !this.content.isBlank();
    }

    /**
     * 更新资讯文章的基本信息。
     * 仅更新非空参数，同时刷新最后更新时间。
     *
     * @param title    新标题，为 null 则不更新
     * @param summary  新摘要，为 null 则不更新
     * @param content  新内容，为 null 则不更新
     * @param category 新分类，为 null 则不更新
     * @param author   新作者，为 null 则不更新
     */
    public void updateBasicInfo(String title, String summary, String content, String category, String author) {
        if (title != null && !title.isBlank()) {
            this.title = title;
        }
        if (summary != null && !summary.isBlank()) {
            this.summary = summary;
        }
        if (content != null && !content.isBlank()) {
            this.content = content;
        }
        if (category != null && !category.isBlank()) {
            this.category = category;
        }
        if (author != null && !author.isBlank()) {
            this.author = author;
        }
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记资讯为已爬取状态。
     */
    public void markAsCrawled() {
        this.isCrawled = CRAWLED_YES;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 标记资讯为未爬取状态。
     */
    public void markAsNotCrawled() {
        this.isCrawled = CRAWLED_NO;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 更新发布时间。
     *
     * @param publishDate 新的发布时间
     */
    public void updatePublishDate(LocalDateTime publishDate) {
        this.publishDate = publishDate;
        this.lastUpdateDateTime = LocalDateTime.now();
    }

    /**
     * 判断当前资讯是否来自指定来源。
     *
     * @param source 待判定的来源
     * @return 如果当前资讯来源与参数匹配则返回 true，否则返回 false
     */
    public boolean isFromSource(String source) {
        return this.source != null && this.source.equals(source);
    }

    /**
     * 判断当前资讯是否属于指定分类。
     *
     * @param category 待判定的分类
     * @return 如果当前资讯分类与参数匹配则返回 true，否则返回 false
     */
    public boolean isInCategory(String category) {
        return this.category != null && this.category.equals(category);
    }
}