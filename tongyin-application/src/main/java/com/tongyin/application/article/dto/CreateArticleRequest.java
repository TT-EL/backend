package com.tongyin.application.article.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(description = "创建资讯请求")
public class CreateArticleRequest {

    @NotBlank(message = "标题不能为空")
    @Schema(description = "标题")
    private String title;

    @NotBlank(message = "URL不能为空")
    @Schema(description = "URL")
    private String url;

    @Schema(description = "摘要")
    private String summary;

    @NotBlank(message = "来源不能为空")
    @Schema(description = "来源")
    private String source;

    @Schema(description = "分类")
    private String category;

    @Schema(description = "作者")
    private String author;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "发布时间")
    private String publishDate;
}