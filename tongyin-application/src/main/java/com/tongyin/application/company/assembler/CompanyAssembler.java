package com.tongyin.application.company.assembler;

import com.tongyin.application.company.dto.CompanyResponse;
import com.tongyin.domain.company.model.Company;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyAssembler {

    CompanyResponse toResponse(Company company);

    List<CompanyResponse> toResponseList(List<Company> companies);
}
