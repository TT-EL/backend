package com.tongyin.application.company.service.impl;

import com.tongyin.application.company.dto.CompanyResponse;
import com.tongyin.application.company.dto.CreateCompanyRequest;
import com.tongyin.application.company.dto.UpdateCompanyRequest;
import com.tongyin.application.company.service.CompanyApplicationService;
import com.tongyin.domain.company.model.Company;
import com.tongyin.domain.company.service.CompanyDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 公司应用服务实现，编排公司CRUD和状态管理业务流程。
 * <p>
 * 负责将请求DTO转换为领域服务所需的参数，调用领域服务完成业务操作，
 * 并将领域模型转换为响应DTO返回给上层。事务边界在此层控制。
 * </p>
 */
@Service
@Transactional
public class CompanyApplicationServiceImpl implements CompanyApplicationService {

    private final CompanyDomainService companyDomainService;

    /**
     * 构造函数，注入公司领域服务。
     *
     * @param companyDomainService 公司领域服务
     */
    public CompanyApplicationServiceImpl(CompanyDomainService companyDomainService) {
        this.companyDomainService = companyDomainService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CompanyResponse createCompany(CreateCompanyRequest request, String operator) {
        Company company = companyDomainService.createCompany(
                request.getCompanyCode(),
                request.getCompanyName(),
                request.getShortName(),
                request.getUnifiedCreditCode(),
                request.getLandlinePhone(),
                request.getEntityType(),
                request.getIndustry(),
                request.getEmployeeRange(),
                request.getAnnualRevenue(),
                request.getCompanyRank(),
                request.getAddress(),
                request.getProvince(),
                request.getCity(),
                request.getDistrict(),
                operator
        );
        return toResponse(company);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CompanyResponse getCompanyById(Long companyId) {
        Company company = companyDomainService.getCompanyById(companyId);
        return toResponse(company);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CompanyResponse getCompanyByCode(String companyCode) {
        Company company = companyDomainService.getCompanyByCode(companyCode);
        return toResponse(company);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CompanyResponse updateCompany(Long companyId, UpdateCompanyRequest request, String operator) {
        Company company = companyDomainService.updateCompanyBasicInfo(
                companyId,
                request.getCompanyName(),
                request.getShortName(),
                request.getLandlinePhone(),
                request.getEntityType(),
                request.getIndustry(),
                request.getEmployeeRange(),
                request.getAnnualRevenue(),
                request.getCompanyRank(),
                operator
        );
        
        if (request.getAddress() != null || request.getProvince() != null 
            || request.getCity() != null || request.getDistrict() != null) {
            company = companyDomainService.updateCompanyAddress(
                    companyId,
                    request.getAddress(),
                    request.getProvince(),
                    request.getCity(),
                    request.getDistrict(),
                    operator
            );
        }
        
        return toResponse(company);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void activateCompany(Long companyId, String operator) {
        companyDomainService.activateCompany(companyId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deactivateCompany(Long companyId, String operator) {
        companyDomainService.deactivateCompany(companyId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteCompany(Long companyId, String operator) {
        companyDomainService.deleteCompany(companyId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CompanyResponse> listAllCompanies() {
        List<Company> companies = companyDomainService.listAllCompanies();
        return companies.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CompanyResponse> listCompaniesByLocation(String province, String city) {
        List<Company> companies = companyDomainService.listCompaniesByLocation(province, city);
        return companies.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CompanyResponse> listEffectiveCompanies() {
        List<Company> companies = companyDomainService.listEffectiveCompanies();
        return companies.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 将公司领域模型转换为响应DTO。
     *
     * @param company 公司领域模型
     * @return 公司响应数据传输对象
     */
    private CompanyResponse toResponse(Company company) {
        return CompanyResponse.builder()
                .companyId(company.getCompanyId())
                .companyCode(company.getCompanyCode())
                .companyName(company.getCompanyName())
                .shortName(company.getShortName())
                .unifiedCreditCode(company.getUnifiedCreditCode())
                .landlinePhone(company.getLandlinePhone())
                .establishedDate(company.getEstablishedDate())
                .entityType(company.getEntityType())
                .industry(company.getIndustry())
                .employeeRange(company.getEmployeeRange())
                .annualRevenue(company.getAnnualRevenue())
                .companyRank(company.getCompanyRank())
                .address(company.getAddress())
                .province(company.getProvince())
                .city(company.getCity())
                .district(company.getDistrict())
                .effectiveFlag(company.getEffectiveFlag())
                .createdBy(company.getCreatedBy())
                .createDateTime(company.getCreateDateTime())
                .lastUpdateBy(company.getLastUpdateBy())
                .lastUpdateDateTime(company.getLastUpdateDateTime())
                .description(company.getDescription())
                .build();
    }
}
