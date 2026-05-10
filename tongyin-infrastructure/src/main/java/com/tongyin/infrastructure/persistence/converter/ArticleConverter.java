package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.article.model.Article;
import com.tongyin.infrastructure.persistence.po.ArticlePO;
import org.mapstruct.Mapper;

/**
 * 资讯聚合根与持久化对象的转换器。
 */
@Mapper(componentModel = "spring")
public interface ArticleConverter {

    ArticlePO toPO(Article article);

    Article toDomain(ArticlePO po);
}