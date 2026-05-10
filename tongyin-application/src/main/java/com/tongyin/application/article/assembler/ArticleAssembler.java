package com.tongyin.application.article.assembler;

import com.tongyin.application.article.dto.ArticleResponse;
import com.tongyin.domain.article.model.Article;
import com.tongyin.infrastructure.persistence.po.ArticlePO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Mapper(componentModel = "spring")
public interface ArticleAssembler {

    @Mapping(source = "articleId", target = "id")
    @Mapping(target = "publishDate", source = "publishDate", qualifiedByName = "formatDateTime")
    @Mapping(target = "createdAt", source = "createDateTime", qualifiedByName = "formatDateTime")
    @Mapping(target = "updatedAt", source = "lastUpdateDateTime", qualifiedByName = "formatDateTime")
    ArticleResponse toResponse(Article article);

    @Mapping(source = "articleId", target = "id")
    @Mapping(target = "publishDate", source = "publishDate", qualifiedByName = "formatDateTime")
    @Mapping(target = "createdAt", source = "createDateTime", qualifiedByName = "formatDateTime")
    @Mapping(target = "updatedAt", source = "lastUpdateDateTime", qualifiedByName = "formatDateTime")
    ArticleResponse toResponseFromPO(ArticlePO po);

    @Named("formatDateTime")
    default String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return null;
        return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
