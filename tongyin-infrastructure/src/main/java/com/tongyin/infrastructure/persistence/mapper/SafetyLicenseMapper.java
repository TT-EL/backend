package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.SafetyLicensePO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 安全许可证MyBatis-Plus Mapper接口
 * <p>
 * 继承MyBatis-Plus的BaseMapper，提供对 ty_safety_license_t 表的基础CRUD操作。
 * 属于基础设施层（Infrastructure Layer）的数据访问组件。
 * </p>
 *
 * @author tongyin
 */
@Mapper
public interface SafetyLicenseMapper extends BaseMapper<SafetyLicensePO> {
}
