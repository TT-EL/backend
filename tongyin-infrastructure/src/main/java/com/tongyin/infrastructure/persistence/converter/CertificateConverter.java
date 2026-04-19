package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.certificate.model.Certificate;
import com.tongyin.infrastructure.persistence.po.CertificatePO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 证书对象转换器。
 * <p>
 * 基于MapStruct实现领域模型（Certificate）与持久化对象（CertificatePO）之间的双向转换。
 * 作为防腐层（Anticorruption Layer）的一部分，隔离领域模型与数据库模型的差异。
 * </p>
 * <p>
 * DDD角色：转换器（Converter），属于基础设施层，实现领域层仓储接口所需的模型转换。
 * </p>
 */
@Mapper(componentModel = "spring")
public interface CertificateConverter {

    /**
     * 将持久化对象转换为领域模型。
     *
     * @param po 证书持久化对象
     * @return 证书领域模型
     */
    @Mapping(source = "certificateId", target = "certificateId")
    Certificate toDomain(CertificatePO po);

    /**
     * 将领域模型转换为持久化对象。
     *
     * @param domain 证书领域模型
     * @return 证书持久化对象
     */
    @Mapping(source = "certificateId", target = "certificateId")
    CertificatePO toPO(Certificate domain);
}
