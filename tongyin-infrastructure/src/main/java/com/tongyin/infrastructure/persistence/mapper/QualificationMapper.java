package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.QualificationPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 资质Mapper接口，基于MyBatis-Plus提供资质持久化对象的数据库访问能力。
 * <p>
 * 继承 BaseMapper 自动获得标准的CRUD操作方法，
 * 无需手写XML映射文件即可完成对 ty_qualification_t 表的基本数据操作。
 * </p>
 */
@Mapper
public interface QualificationMapper extends BaseMapper<QualificationPO> {
}
