package com.tongyin.application.personnel.assembler;

import com.tongyin.application.personnel.dto.PersonnelResponse;
import com.tongyin.domain.personnel.model.Personnel;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonnelAssembler {

    PersonnelResponse toResponse(Personnel personnel);

    List<PersonnelResponse> toResponseList(List<Personnel> personnelList);
}
