package com.tongyin.domain.article.repository;

import com.tongyin.domain.article.model.Article;

import java.util.List;
import java.util.Optional;

/**
 * 资讯仓储接口，定义资讯聚合根的持久化契约。
 * <p>
 * 遵循DDD仓储模式，隔离领域模型与基础设施层的数据访问细节。
 * 提供资讯聚合根的增删改查及多维度查询能力。
 * </p>
 */
public interface ArticleRepository {

    /**
     * 保存资讯聚合根。
     * 如果资讯ID为 null 则执行新增，否则执行更新。
     *
     * @param article 待保存的资讯聚合根
     * @return 保存后的资讯聚合根（含生成的主键）
     */
    Article save(Article article);

    /**
     * 根据资讯ID查询资讯聚合根。
     *
     * @param articleId 资讯主键ID
     * @return 包含资讯聚合根的 Optional，未找到时为空
     */
    Optional<Article> findById(Long articleId);

    /**
     * 根据URL查询资讯聚合根。
     *
     * @param url 资讯URL
     * @return 包含资讯聚合根的 Optional，未找到时为空
     */
    Optional<Article> findByUrl(String url);

    /**
     * 判断指定URL是否已存在。
     *
     * @param url 资讯URL
     * @return 存在时返回 true，否则返回 false
     */
    boolean existsByUrl(String url);

    /**
     * 查询所有资讯聚合根。
     *
     * @return 资讯聚合根列表
     */
    List<Article> findAll();

    /**
     * 根据来源查询资讯聚合根。
     *
     * @param source 来源
     * @return 符合来源的资讯聚合根列表
     */
    List<Article> findBySource(String source);

    /**
     * 根据分类查询资讯聚合根。
     *
     * @param category 分类
     * @return 符合分类的资讯聚合根列表
     */
    List<Article> findByCategory(String category);

    /**
     * 根据来源和分类联合查询资讯聚合根。
     *
     * @param source   来源
     * @param category 分类
     * @return 符合条件的资讯聚合根列表
     */
    List<Article> findBySourceAndCategory(String source, String category);

    /**
     * 根据资讯ID删除资讯记录。
     *
     * @param articleId 资讯主键ID
     */
    void deleteById(Long articleId);
}