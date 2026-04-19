package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.qualificationdetail.model.QualificationDetail;
import com.tongyin.infrastructure.persistence.po.QualificationDetailPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 资质明细对象转换器
 * <p>
 * 使用MapStruct实现领域模型（QualificationDetail）与持久化对象（QualificationDetailPO）之间的双向转换。
 * 属于DDD基础设施层，负责隔离领域模型与数据库持久化对象的结构差异。
 * </p>
 */
@Mapper(componentModel = "spring")
public interface QualificationDetailConverter {
    /**
     * 将持久化对象转换为领域模型
     *
     * @param po 资质明细持久化对象
     * @return 资质明细领域模型
     */
    @Mapping(source = "qualificationDetailId", target = "qualificationDetailId")
    QualificationDetail toDomain(QualificationDetailPO po);

    /**
     * 将领域模型转换为持久化对象
     *
     * @param domain 资质明细领域模型
     * @return 资质明细持久化对象
     */
    @Mapping(source = "qualificationDetailId", target = "qualificationDetailId")
    QualificationDetailPO toPO(QualificationDetail domain);
}
