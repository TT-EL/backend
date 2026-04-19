package com.tongyin.domain.article.service;

import com.tongyin.domain.article.model.Article;
import com.tongyin.domain.article.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 资讯领域服务，封装资讯创建、状态流转和内容管理等核心业务规则。
 * <p>
 * 在DDD中承担跨聚合或复杂业务逻辑的编排职责，确保资讯的唯一性约束、
 * 状态流转合法性和内容完整性等核心不变量。
 * </p>
 */
@Service
public class ArticleDomainService {

    private final ArticleRepository articleRepository;

    /**
     * 构造函数，注入资讯仓储。
     *
     * @param articleRepository 资讯仓储接口
     */
    public ArticleDomainService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    /**
     * 创建新的资讯聚合根。
     * 校验URL唯一性，设置初始爬取状态为未爬取。
     *
     * @param title       文章标题
     * @param url         文章URL
     * @param summary     文章摘要
     * @param source      来源
     * @param category    分类
     * @param author      作者
     * @param content     文章内容
     * @param publishDate 发布时间
     * @return 创建成功的资讯聚合根
     * @throws IllegalArgumentException 当URL已存在时抛出
     */
    public Article createArticle(String title, String url, String summary, String source,
                                  String category, String author, String content, LocalDateTime publishDate) {
        if (articleRepository.existsByUrl(url)) {
            throw new IllegalArgumentException("资讯URL已存在");
        }

        Article article = Article.builder()
                .title(title)
                .url(url)
                .summary(summary)
                .source(source)
                .category(category)
                .author(author)
                .content(content)
                .publishDate(publishDate)
                .isCrawled(Article.CRAWLED_NO)
                .createDateTime(LocalDateTime.now())
                .lastUpdateDateTime(LocalDateTime.now())
                .build();

        return articleRepository.save(article);
    }

    /**
     * 根据资讯ID查询资讯聚合根。
     *
     * @param articleId 资讯主键ID
     * @return 资讯聚合根
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public Article getArticleById(Long articleId) {
        return articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));
    }

    /**
     * 根据URL查询资讯聚合根。
     *
     * @param url 资讯URL
     * @return 资讯聚合根
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public Article getArticleByUrl(String url) {
        return articleRepository.findByUrl(url)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));
    }

    /**
     * 更新资讯文章的基本信息（标题、摘要、内容、分类、作者）。
     *
     * @param articleId 资讯主键ID
     * @param title     新标题
     * @param summary   新摘要
     * @param content   新内容
     * @param category  新分类
     * @param author    新作者
     * @return 更新后的资讯聚合根
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public Article updateArticle(Long articleId, String title, String summary,
                                  String content, String category, String author) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));

        article.updateBasicInfo(title, summary, content, category, author);
        return articleRepository.save(article);
    }

    /**
     * 更新资讯发布时间。
     *
     * @param articleId  资讯主键ID
     * @param publishDate 新发布时间
     * @return 更新后的资讯聚合根
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public Article updatePublishDate(Long articleId, LocalDateTime publishDate) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));

        article.updatePublishDate(publishDate);
        return articleRepository.save(article);
    }

    /**
     * 标记资讯为已爬取状态。
     *
     * @param articleId 资讯主键ID
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public void markAsCrawled(Long articleId) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));

        article.markAsCrawled();
        articleRepository.save(article);
    }

    /**
     * 标记资讯为未爬取状态。
     *
     * @param articleId 资讯主键ID
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public void markAsNotCrawled(Long articleId) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));

        article.markAsNotCrawled();
        articleRepository.save(article);
    }

    /**
     * 删除指定资讯。
     *
     * @param articleId 资讯主键ID
     * @throws IllegalArgumentException 当资讯不存在时抛出
     */
    public void deleteArticle(Long articleId) {
        Article article = articleRepository.findById(articleId)
                .orElseThrow(() -> new IllegalArgumentException("资讯不存在"));

        articleRepository.deleteById(articleId);
    }

    /**
     * 查询所有资讯聚合根。
     *
     * @return 资讯聚合根列表
     */
    public List<Article> listAllArticles() {
        return articleRepository.findAll();
    }

    /**
     * 根据来源查询资讯聚合根。
     *
     * @param source 来源
     * @return 符合来源的资讯聚合根列表
     */
    public List<Article> listArticlesBySource(String source) {
        return articleRepository.findBySource(source);
    }

    /**
     * 根据分类查询资讯聚合根。
     *
     * @param category 分类
     * @return 符合分类的资讯聚合根列表
     */
    public List<Article> listArticlesByCategory(String category) {
        return articleRepository.findByCategory(category);
    }

    /**
     * 根据来源和分类联合查询资讯聚合根。
     *
     * @param source   来源
     * @param category 分类
     * @return 符合条件的资讯聚合根列表
     */
    public List<Article> listArticlesBySourceAndCategory(String source, String category) {
        return articleRepository.findBySourceAndCategory(source, category);
    }

    /**
     * 批量检测并标记所有已爬取但内容为空的资讯。
     * 遍历全量资讯数据，将满足条件的记录自动标记为未爬取状态。
     */
    public void checkAndResetEmptyArticles() {
        List<Article> allArticles = articleRepository.findAll();
        for (Article article : allArticles) {
            if (article.isCrawled() && !article.hasContent()) {
                article.markAsNotCrawled();
                articleRepository.save(article);
            }
        }
    }
}