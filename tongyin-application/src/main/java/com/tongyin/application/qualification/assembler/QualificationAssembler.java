package com.tongyin.application.qualification.assembler;

import com.tongyin.application.qualification.dto.QualificationResponse;
import com.tongyin.domain.qualification.model.Qualification;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QualificationAssembler {

    @Mapping(target = "expired", expression = "java(qualification.isExpired())")
    QualificationResponse toResponse(Qualification qualification);

    List<QualificationResponse> toResponseList(List<Qualification> qualifications);
}
