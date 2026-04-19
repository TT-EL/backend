package com.tongyin.application.dashboard.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "待办事项响应")
public class TodoResponse {

    @Schema(description = "待办ID")
    private Long id;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "描述")
    private String description;

    @Schema(description = "分类")
    private String category;

    @Schema(description = "优先级")
    private String priority;

    @Schema(description = "截止日期")
    private String dueDate;

    @Schema(description = "跳转链接")
    private String link;

    @Schema(description = "是否已完成")
    private Boolean isCompleted;

    @Schema(description = "创建时间")
    private String createTime;
}