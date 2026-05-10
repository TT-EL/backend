package com.tongyin.application.qualificationdetail.assembler;

import com.tongyin.application.qualificationdetail.dto.QualificationDetailResponse;
import com.tongyin.domain.qualificationdetail.model.QualificationDetail;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface QualificationDetailAssembler {

    @Mapping(target = "seqCodeDesc", expression = "java(detail.getSeqCodeDescription())")
    @Mapping(target = "levelCodeDesc", expression = "java(detail.getLevelCodeDescription())")
    QualificationDetailResponse toResponse(QualificationDetail detail);

    List<QualificationDetailResponse> toResponseList(List<QualificationDetail> details);
}
