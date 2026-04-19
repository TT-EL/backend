package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.article.model.Article;
import com.tongyin.infrastructure.persistence.po.ArticlePO;
import org.springframework.stereotype.Component;

/**
 * 资讯聚合根与持久化对象的转换器。
 */
@Component
public class ArticleConverter {

    public ArticlePO toPO(Article article) {
        if (article == null) return null;
        return ArticlePO.builder()
                .articleId(article.getArticleId())
                .title(article.getTitle())
                .url(article.getUrl())
                .summary(article.getSummary())
                .publishDate(article.getPublishDate())
                .source(article.getSource())
                .category(article.getCategory())
                .author(article.getAuthor())
                .content(article.getContent())
                .isCrawled(article.getIsCrawled())
                .createDateTime(article.getCreateDateTime())
                .lastUpdateDateTime(article.getLastUpdateDateTime())
                .build();
    }

    public Article toDomain(ArticlePO po) {
        if (po == null) return null;
        return Article.builder()
                .articleId(po.getArticleId())
                .title(po.getTitle())
                .url(po.getUrl())
                .summary(po.getSummary())
                .publishDate(po.getPublishDate())
                .source(po.getSource())
                .category(po.getCategory())
                .author(po.getAuthor())
                .content(po.getContent())
                .isCrawled(po.getIsCrawled())
                .createDateTime(po.getCreateDateTime())
                .lastUpdateDateTime(po.getLastUpdateDateTime())
                .build();
    }
}