package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.PersonnelPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 人员MyBatis-Plus Mapper接口
 * <p>
 * 继承MyBatis-Plus的BaseMapper，提供人员PO的基础CRUD操作能力。
 * </p>
 *
 * <p>DDD角色：基础设施层 - 数据访问映射器</p>
 */
@Mapper
public interface PersonnelMapper extends BaseMapper<PersonnelPO> {
}
