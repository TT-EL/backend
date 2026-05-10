package com.tongyin.application.certificate.assembler;

import com.tongyin.application.certificate.dto.CertificateResponse;
import com.tongyin.domain.certificate.model.Certificate;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.AfterMapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CertificateAssembler {

    @Mapping(target = "expired", expression = "java(certificate.isExpired())")
    @Mapping(target = "expiringSoon", expression = "java(certificate.isExpiringSoon(30))")
    CertificateResponse toResponse(Certificate certificate);

    List<CertificateResponse> toResponseList(List<Certificate> certificates);
}
