package com.tongyin.application.safetylicense.service.impl;

import com.tongyin.application.safetylicense.dto.CreateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.dto.SafetyLicenseResponse;
import com.tongyin.application.safetylicense.dto.UpdateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.service.SafetyLicenseApplicationService;
import com.tongyin.domain.safetylicense.model.SafetyLicense;
import com.tongyin.domain.safetylicense.service.SafetyLicenseDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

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

    /**
     * 构造函数，注入安全许可证领域服务
     *
     * @param safetyLicenseDomainService 安全许可证领域服务实例
     */
    public SafetyLicenseApplicationServiceImpl(SafetyLicenseDomainService safetyLicenseDomainService) {
        this.safetyLicenseDomainService = safetyLicenseDomainService;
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
        return toResponse(license);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SafetyLicenseResponse getSafetyLicenseById(Long safetyLicenseId) {
        SafetyLicense license = safetyLicenseDomainService.getSafetyLicenseById(safetyLicenseId);
        return toResponse(license);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SafetyLicenseResponse getSafetyLicenseByLicenseNo(String licenseNo) {
        SafetyLicense license = safetyLicenseDomainService.getSafetyLicenseByLicenseNo(licenseNo);
        return toResponse(license);
    }

    /**
     * {@inheritDoc}
     */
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
        return toResponse(license);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SafetyLicenseResponse updateLicenseStatus(Long safetyLicenseId, String status, String operator) {
        SafetyLicense license = safetyLicenseDomainService.updateLicenseStatus(safetyLicenseId, status, operator);
        return toResponse(license);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markAsExpired(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsExpired(safetyLicenseId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markAsRevoked(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsRevoked(safetyLicenseId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markAsExtending(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsExtending(safetyLicenseId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markAsNormal(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.markAsNormal(safetyLicenseId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteSafetyLicense(Long safetyLicenseId, String operator) {
        safetyLicenseDomainService.deleteSafetyLicense(safetyLicenseId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicenseResponse> listAllSafetyLicenses() {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listAllSafetyLicenses();
        return licenses.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicenseResponse> listSafetyLicensesByCompanyId(Long companyId) {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listSafetyLicensesByCompanyId(companyId);
        return licenses.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicenseResponse> listSafetyLicensesByStatus(String status) {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listSafetyLicensesByStatus(status);
        return licenses.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicenseResponse> listExpiredSafetyLicenses() {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listExpiredSafetyLicenses();
        return licenses.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicenseResponse> listExpiringSoonSafetyLicenses(int days) {
        List<SafetyLicense> licenses = safetyLicenseDomainService.listExpiringSoonSafetyLicenses(days);
        return licenses.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void checkAndMarkExpiredLicenses() {
        safetyLicenseDomainService.checkAndMarkExpiredLicenses();
    }

    /**
     * 将领域对象转换为响应DTO
     * <p>
     * 提取领域对象中的所有属性，并计算是否已过期和是否即将到期（30天内）的标志位。
     * </p>
     *
     * @param license 安全许可证领域对象
     * @return 安全许可证响应DTO
     */
    private SafetyLicenseResponse toResponse(SafetyLicense license) {
        return SafetyLicenseResponse.builder()
                .safetyLicenseId(license.getSafetyLicenseId())
                .companyId(license.getCompanyId())
                .licenseNo(license.getLicenseNo())
                .issueAuthority(license.getIssueAuthority())
                .licenseStatus(license.getLicenseStatus())
                .validFrom(license.getValidFrom())
                .validTo(license.getValidTo())
                .permitScope(license.getPermitScope())
                .expired(license.isExpired())
                .expiringSoon(license.isExpiringSoon(30))
                .createdBy(license.getCreatedBy())
                .createDateTime(license.getCreateDateTime())
                .lastUpdateBy(license.getLastUpdateBy())
                .lastUpdateDateTime(license.getLastUpdateDateTime())
                .description(license.getDescription())
                .build();
    }
}
