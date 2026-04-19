package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.CompanyPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 公司MyBatis-Plus映射器接口。
 * <p>
 * 继承MyBatis-Plus的BaseMapper，自动获得对公司持久化对象CompanyPO的
 * 标准CRUD操作能力，无需编写XML映射文件。
 * </p>
 */
@Mapper
public interface CompanyMapper extends BaseMapper<CompanyPO> {
}
