package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.qualification.model.Qualification;
import com.tongyin.infrastructure.persistence.po.QualificationPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 资质对象转换器，基于MapStruct实现领域模型与持久化对象之间的双向转换。
 * <p>
 * 负责在领域层的 Qualification 聚合根和基础设施层的 QualificationPO 持久化对象之间
 * 进行属性映射，隔离不同层的数据模型差异。
 * </p>
 */
@Mapper(componentModel = "spring")
public interface QualificationConverter {

    /**
     * 将持久化对象转换为领域模型。
     *
     * @param po 持久化对象
     * @return 领域模型聚合根
     */
    @Mapping(source = "qualificationId", target = "qualificationId")
    Qualification toDomain(QualificationPO po);

    /**
     * 将领域模型转换为持久化对象。
     *
     * @param domain 领域模型聚合根
     * @return 持久化对象
     */
    @Mapping(source = "qualificationId", target = "qualificationId")
    QualificationPO toPO(Qualification domain);
}
