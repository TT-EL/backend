package com.tongyin.infrastructure.persistence.repository;

import com.tongyin.domain.article.model.Article;
import com.tongyin.domain.article.repository.ArticleRepository;
import com.tongyin.infrastructure.persistence.converter.ArticleConverter;
import com.tongyin.infrastructure.persistence.mapper.ArticleMapper;
import com.tongyin.infrastructure.persistence.po.ArticlePO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ArticleRepositoryImpl implements ArticleRepository {

    private final ArticleMapper articleMapper;
    private final ArticleConverter articleConverter;

    public ArticleRepositoryImpl(ArticleMapper articleMapper, ArticleConverter articleConverter) {
        this.articleMapper = articleMapper;
        this.articleConverter = articleConverter;
    }

    @Override
    public Article save(Article article) {
        ArticlePO po = articleConverter.toPO(article);
        if (po.getArticleId() == null) {
            articleMapper.insert(po);
        } else {
            articleMapper.updateById(po);
        }
        return articleConverter.toDomain(po);
    }

    @Override
    public Optional<Article> findById(Long articleId) {
        ArticlePO po = articleMapper.selectById(articleId);
        return Optional.ofNullable(po).map(articleConverter::toDomain);
    }

    @Override
    public Optional<Article> findByUrl(String url) {
        ArticlePO po = articleMapper.selectByUrl(url);
        return Optional.ofNullable(po).map(articleConverter::toDomain);
    }

    @Override
    public boolean existsByUrl(String url) {
        return articleMapper.existsByUrl(url);
    }

    @Override
    public List<Article> findAll() {
        List<ArticlePO> poList = articleMapper.selectAll();
        return poList.stream().map(articleConverter::toDomain).toList();
    }

    @Override
    public List<Article> findBySource(String source) {
        List<ArticlePO> poList = articleMapper.selectBySource(source);
        return poList.stream().map(articleConverter::toDomain).toList();
    }

    @Override
    public List<Article> findByCategory(String category) {
        List<ArticlePO> poList = articleMapper.selectByCategory(category);
        return poList.stream().map(articleConverter::toDomain).toList();
    }

    @Override
    public List<Article> findBySourceAndCategory(String source, String category) {
        List<ArticlePO> poList = articleMapper.selectBySourceAndCategory(source, category);
        return poList.stream().map(articleConverter::toDomain).toList();
    }

    @Override
    public void deleteById(Long articleId) {
        articleMapper.deleteById(articleId);
    }
}