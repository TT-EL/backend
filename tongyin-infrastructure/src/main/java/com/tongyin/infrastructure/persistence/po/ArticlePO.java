package com.tongyin.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ty_articles_t")
public class ArticlePO {

    @TableId(value = "article_id", type = IdType.AUTO)
    private Long articleId;

    private String title;

    private String url;

    private String summary;

    private LocalDateTime publishDate;

    private String source;

    private String category;

    private String author;

    private String content;

    private Boolean isCrawled;

    private String createdBy;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createDateTime;

    private String lastUpdateBy;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime lastUpdateDateTime;

    @TableLogic(value = "N", delval = "Y")
    @TableField(fill = FieldFill.INSERT)
    private String deleteFlag;
}