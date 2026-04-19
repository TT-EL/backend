package com.tongyin.application.article.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "资讯详情响应")
public class ArticleResponse {

    @Schema(description = "资讯ID")
    private Long id;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "URL")
    private String url;

    @Schema(description = "摘要")
    private String summary;

    @Schema(description = "发布时间")
    private String publishDate;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "分类")
    private String category;

    @Schema(description = "作者")
    private String author;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "是否已爬取")
    private Boolean isCrawled;

    @Schema(description = "创建时间")
    private String createdAt;

    @Schema(description = "更新时间")
    private String updatedAt;
}