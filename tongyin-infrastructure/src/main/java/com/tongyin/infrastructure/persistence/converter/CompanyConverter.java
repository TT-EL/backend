package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.company.model.Company;
import com.tongyin.infrastructure.persistence.po.CompanyPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 公司领域模型与持久化对象转换器。
 * <p>
 * 基于MapStruct实现Company（领域模型）与CompanyPO（持久化对象）之间的双向转换，
 * 确保领域层与基础设施层的数据模型隔离。
 * </p>
 */
@Mapper(componentModel = "spring")
public interface CompanyConverter {
    /**
     * 将持久化对象转换为领域模型。
     *
     * @param po 公司持久化对象
     * @return 公司领域模型
     */
    @Mapping(source = "companyId", target = "companyId")
    Company toDomain(CompanyPO po);

    /**
     * 将领域模型转换为持久化对象。
     *
     * @param domain 公司领域模型
     * @return 公司持久化对象
     */
    @Mapping(source = "companyId", target = "companyId")
    CompanyPO toPO(Company domain);
}
