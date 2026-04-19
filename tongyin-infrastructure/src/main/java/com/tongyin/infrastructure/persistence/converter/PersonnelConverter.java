package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.personnel.model.Personnel;
import com.tongyin.infrastructure.persistence.po.PersonnelPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 人员对象转换器
 * <p>
 * 基于MapStruct实现领域模型（Personnel）与持久化对象（PersonnelPO）之间的双向转换，
 * 保证领域层与基础设施层的数据模型隔离。
 * </p>
 *
 * <p>DDD角色：基础设施层 - 转换器（Converter）</p>
 */
@Mapper(componentModel = "spring")
public interface PersonnelConverter {
    /**
     * 将持久化对象转换为领域模型
     *
     * @param po 人员持久化对象
     * @return 人员领域模型
     */
    @Mapping(source = "personnelId", target = "personnelId")
    Personnel toDomain(PersonnelPO po);

    /**
     * 将领域模型转换为持久化对象
     *
     * @param domain 人员领域模型
     * @return 人员持久化对象
     */
    @Mapping(source = "personnelId", target = "personnelId")
    PersonnelPO toPO(Personnel domain);
}
