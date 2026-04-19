package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.ArticlePO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ArticleMapper extends BaseMapper<ArticlePO> {

    List<ArticlePO> selectAll();

    ArticlePO selectByUrl(String url);

    List<ArticlePO> selectBySource(String source);

    List<ArticlePO> selectByCategory(String category);

    List<ArticlePO> selectBySourceAndCategory(String source, String category);

    boolean existsByUrl(String url);
}