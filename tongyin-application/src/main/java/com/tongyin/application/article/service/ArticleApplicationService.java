package com.tongyin.application.article.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tongyin.application.article.dto.*;
import com.tongyin.domain.article.model.Article;
import com.tongyin.domain.article.service.ArticleDomainService;
import com.tongyin.infrastructure.persistence.po.ArticlePO;
import com.tongyin.infrastructure.persistence.mapper.ArticleMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class ArticleApplicationService {

    private final ArticleDomainService articleDomainService;
    private final ArticleMapper articleMapper;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ArticleApplicationService(ArticleDomainService articleDomainService, ArticleMapper articleMapper) {
        this.articleDomainService = articleDomainService;
        this.articleMapper = articleMapper;
    }

    @Transactional
    public ArticleResponse create(CreateArticleRequest request) {
        LocalDateTime publishDate = null;
        if (StringUtils.hasText(request.getPublishDate())) {
            publishDate = LocalDateTime.parse(request.getPublishDate(), formatter);
        }
        
        Article article = articleDomainService.createArticle(
                request.getTitle(),
                request.getUrl(),
                request.getSummary(),
                request.getSource(),
                request.getCategory(),
                request.getAuthor(),
                request.getContent(),
                publishDate
        );
        return toResponse(article);
    }

    public ArticleResponse findById(Long articleId) {
        Article article = articleDomainService.getArticleById(articleId);
        return toResponse(article);
    }

    public Page<ArticleResponse> query(ArticleQueryRequest request) {
        LambdaQueryWrapper<ArticlePO> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(request.getTitle())) {
            wrapper.like(ArticlePO::getTitle, request.getTitle());
        }
        if (StringUtils.hasText(request.getSource())) {
            wrapper.eq(ArticlePO::getSource, request.getSource());
        }
        if (StringUtils.hasText(request.getCategory())) {
            wrapper.eq(ArticlePO::getCategory, request.getCategory());
        }
        
        wrapper.orderByDesc(ArticlePO::getCreateDateTime);
        
        Page<ArticlePO> page = new Page<>(request.getPage(), request.getSize());
        Page<ArticlePO> result = articleMapper.selectPage(page, wrapper);
        
        Page<ArticleResponse> responsePage = new Page<>();
        responsePage.setRecords(result.getRecords().stream().map(this::toResponseFromPO).toList());
        responsePage.setTotal(result.getTotal());
        responsePage.setSize(result.getSize());
        responsePage.setCurrent(result.getCurrent());
        responsePage.setPages(result.getPages());
        
        return responsePage;
    }

    @Transactional
    public ArticleResponse update(Long articleId, UpdateArticleRequest request) {
        Article article = articleDomainService.updateArticle(
                articleId,
                request.getTitle(),
                request.getSummary(),
                request.getContent(),
                request.getCategory(),
                request.getAuthor()
        );
        return toResponse(article);
    }

    @Transactional
    public void delete(Long articleId) {
        articleDomainService.deleteArticle(articleId);
    }

    private ArticleResponse toResponse(Article article) {
        ArticleResponse response = new ArticleResponse();
        response.setId(article.getArticleId());
        response.setTitle(article.getTitle());
        response.setUrl(article.getUrl());
        response.setSummary(article.getSummary());
        response.setSource(article.getSource());
        response.setCategory(article.getCategory());
        response.setAuthor(article.getAuthor());
        response.setContent(article.getContent());
        response.setIsCrawled(article.getIsCrawled());
        
        if (article.getPublishDate() != null) {
            response.setPublishDate(article.getPublishDate().format(formatter));
        }
        if (article.getCreateDateTime() != null) {
            response.setCreatedAt(article.getCreateDateTime().format(formatter));
        }
        if (article.getLastUpdateDateTime() != null) {
            response.setUpdatedAt(article.getLastUpdateDateTime().format(formatter));
        }
        
        return response;
    }

    private ArticleResponse toResponseFromPO(ArticlePO po) {
        ArticleResponse response = new ArticleResponse();
        response.setId(po.getArticleId());
        response.setTitle(po.getTitle());
        response.setUrl(po.getUrl());
        response.setSummary(po.getSummary());
        response.setSource(po.getSource());
        response.setCategory(po.getCategory());
        response.setAuthor(po.getAuthor());
        response.setContent(po.getContent());
        response.setIsCrawled(po.getIsCrawled());
        
        if (po.getPublishDate() != null) {
            response.setPublishDate(po.getPublishDate().format(formatter));
        }
        if (po.getCreateDateTime() != null) {
            response.setCreatedAt(po.getCreateDateTime().format(formatter));
        }
        if (po.getLastUpdateDateTime() != null) {
            response.setUpdatedAt(po.getLastUpdateDateTime().format(formatter));
        }
        
        return response;
    }
}