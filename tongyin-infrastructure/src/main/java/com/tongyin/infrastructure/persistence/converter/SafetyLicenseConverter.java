package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.safetylicense.model.SafetyLicense;
import com.tongyin.infrastructure.persistence.po.SafetyLicensePO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * 安全许可证对象转换器
 * <p>
 * 基于MapStruct实现领域模型（SafetyLicense）与持久化对象（SafetyLicensePO）之间的双向转换。
 * 属于基础设施层（Infrastructure Layer），负责领域模型与持久化模型之间的映射。
 * </p>
 *
 * @author tongyin
 */
@Mapper(componentModel = "spring")
public interface SafetyLicenseConverter {

    /**
     * 将持久化对象转换为领域对象
     *
     * @param po 安全许可证持久化对象
     * @return 安全许可证领域对象
     */
    @Mapping(source = "safetyLicenseId", target = "safetyLicenseId")
    SafetyLicense toDomain(SafetyLicensePO po);

    /**
     * 将领域对象转换为持久化对象
     *
     * @param domain 安全许可证领域对象
     * @return 安全许可证持久化对象
     */
    @Mapping(source = "safetyLicenseId", target = "safetyLicenseId")
    SafetyLicensePO toPO(SafetyLicense domain);
}
