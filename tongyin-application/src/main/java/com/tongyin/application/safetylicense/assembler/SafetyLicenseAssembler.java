package com.tongyin.application.safetylicense.assembler;

import com.tongyin.application.safetylicense.dto.SafetyLicenseResponse;
import com.tongyin.domain.safetylicense.model.SafetyLicense;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SafetyLicenseAssembler {

    @Mapping(target = "expired", expression = "java(license.isExpired())")
    @Mapping(target = "expiringSoon", expression = "java(license.isExpiringSoon(30))")
    SafetyLicenseResponse toResponse(SafetyLicense license);

    List<SafetyLicenseResponse> toResponseList(List<SafetyLicense> licenses);
}
