package com.tongyin.application.dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "公告响应")
public class AnnouncementResponse {

    @Schema(description = "公告ID")
    private Long id;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "类型")
    private String type;

    @Schema(description = "发布人")
    private String publisher;

    @Schema(description = "发布时间")
    private String publishTime;

    @Schema(description = "是否置顶")
    private Boolean isTop;

    @Schema(description = "是否已读")
    private Boolean isRead;
}