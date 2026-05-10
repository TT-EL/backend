package com.tongyin.application.safetylicense.service.impl;

import com.tongyin.application.safetylicense.dto.CreateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.dto.SafetyLicenseResponse;
import com.tongyin.application.safetylicense.dto.UpdateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.assembler.SafetyLicenseAssembler;
import com.tongyin.application.safetylicense.service.SafetyLicenseApplicationService;
import com.tongyin.domain.safetylicense.model.SafetyLicense;
import com.tongyin.domain.safetylicense.service.SafetyLicenseDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 安全许可证应用服务实现
 * <p>
 * 安全许可证模块应用服务的具体实现，属于应用层（Application Layer）。
 * 负责协调领域服务完成业务操作，将领域对象转换为DTO返回给调用方。
 * 通过@Transactional注解保证事务一致性。
 * </p>
 *
 * @author tongyin
 */
@Service
@Transactional
public class SafetyLicenseApplicationServiceImpl implements SafetyLicenseApplicationService {

    /**
     * 安全许可证领域服务，封装核心业务规则
     */
    private final SafetyLicenseDomainService safetyLicenseDomainService;
    private final SafetyLicenseAssembler safetyLicenseAssembler;

    public SafetyLicenseApplicationServiceImpl(SafetyLicenseDomainService safetyLicenseDomainService, SafetyLicenseAssembler safetyLicenseAssembler) {
        this.safetyLicenseDomainService = safetyLicenseDomainService;
        this.safetyLicenseAssembler = safetyLicenseAssembler;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SafetyLicenseResponse createSafetyLicense(CreateSafetyLicenseRequest request, String operator) {
        SafetyLicense license = safetyLicenseDomainService.createSafetyLicense(
                request.getCompanyId(),
                request.getLicenseNo(),
                request.getIssueAuthority(),
                request.getValidFrom(),
                request.getValidTo(),
                request.getPermitScope(),
                operator
        );
        return safetyLicenseAssembler.toResponse(license);
    }

    @Override
    public SafetyLicenseResponse getSafetyLicenseById(Long safetyLicenseId) {
        SafetyLicense license = safetyLicenseDomainService.getSafetyLicenseById(safetyLicenseId);
        return safetyLicenseAssembler.toResponse(license);
    }

    @Override
    public SafetyLicenseResponse getSafetyLicenseByLicenseNo(String licenseNo) {
        SafetyLicense license = safetyLicenseDomainService.getSafetyLicenseByLicenseNo(licenseNo);
        return safetyLicenseAssembler.toResponse(license);
    }

    @Override
    public SafetyLicenseResponse updateSafetyLicense(Long safetyLicenseId, UpdateSafetyLicenseRequest request, String operator) {
        SafetyLicense license = safetyLicenseDomainService.updateSafetyLicense(
                safetyLicenseId,
                request.getLicenseNo(),
                request.getIssueAuthority(),
                request.getValidFrom(),
                request.getValidTo(),
                request.getPermitScope(),
                operator
        );
        return safetyLicenseAssembler.toResponse(license);
    }

    @Override
    public SafetyLicenseResponse updateLicenseStatus(Long safetyLicenseId, String status, String operator) {
        SafetyLicense license = safetyLicenseDomainService.updateLicenseStatus(safetyLicenseId, status, operator);
        return safetyLicenseAssembler.toResponse(license);
    }

    @Override
    public void markAsExpired(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsExpired(safetyLicenseId, operator);
    }

    @Override
    public void markAsRevoked(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsRevoked(safetyLicenseId, operator);
    }

    @Override
    public void markAsExtending(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsExtending(safetyLicenseId, operator);
    }

    @Override
    public void markAsNormal(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsNormal(safetyLicenseId, operator);
    }

    @Override
    public void deleteSafetyLicense(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.deleteSafetyLicense(safetyLicenseId);
    }

    @Override
    public List<SafetyLicenseResponse> listAllSafetyLicenses() {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listAllSafetyLicenses();
        return safetyLicenseAssembler.toResponseList(licenses);
    }

    @Override
    public List<SafetyLicenseResponse> listSafetyLicensesByCompanyId(Long companyId) {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listSafetyLicensesByCompanyId(companyId);
        return safetyLicenseAssembler.toResponseList(licenses);
    }

    @Override
    public List<SafetyLicenseResponse> listSafetyLicensesByStatus(String status) {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listSafetyLicensesByStatus(status);
        return safetyLicenseAssembler.toResponseList(licenses);
    }

    @Override
    public List<SafetyLicenseResponse> listExpiredSafetyLicenses() {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listExpiredSafetyLicenses();
        return safetyLicenseAssembler.toResponseList(licenses);
    }

    @Override
    public List<SafetyLicenseResponse> listExpiringSoonSafetyLicenses(int days) {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listExpiringSoonSafetyLicenses(days);
        return safetyLicenseAssembler.toResponseList(licenses);
    }

    @Override
    public void checkAndMarkExpiredLicenses() {
        safetyLicenseDomainService.checkAndMarkExpiredLicenses();
    }
}
