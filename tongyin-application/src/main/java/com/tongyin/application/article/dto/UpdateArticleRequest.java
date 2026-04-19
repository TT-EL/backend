package com.tongyin.application.article.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "更新资讯请求")
public class UpdateArticleRequest {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "摘要")
    private String summary;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "分类")
    private String category;

    @Schema(description = "作者")
    private String author;
}