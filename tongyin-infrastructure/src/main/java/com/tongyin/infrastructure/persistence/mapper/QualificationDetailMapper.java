package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.QualificationDetailPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资质明细MyBatis-Plus Mapper接口
 * <p>
 * 继承MyBatis-Plus的BaseMapper，提供资质明细PO的基础CRUD操作。
 * 属于DDD基础设施层的持久化映射组件。
 * </p>
 */
@Mapper
public interface QualificationDetailMapper extends BaseMapper<QualificationDetailPO> {
}
