package com.tongyin.application.certificate.service.impl;

import com.tongyin.application.certificate.dto.CertificateMetricsResponse;
import com.tongyin.application.certificate.dto.CertificateResponse;
import com.tongyin.application.certificate.dto.CreateCertificateRequest;
import com.tongyin.application.certificate.dto.UpdateCertificateRequest;
import com.tongyin.application.certificate.assembler.CertificateAssembler;
import com.tongyin.application.certificate.service.CertificateApplicationService;
import com.tongyin.domain.certificate.model.Certificate;
import com.tongyin.domain.certificate.model.CertificateMetrics;
import com.tongyin.domain.certificate.service.CertificateDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * 证书应用服务实现。
 * <p>
 * 协调证书领域服务完成各项业务用例，负责将领域模型（Certificate）转换为应用层DTO（CertificateResponse）。
 * 通过@Transactional注解保证业务操作的事务一致性。
 * </p>
 * <p>
 * DDD角色：应用服务实现（Application Service Implementation），
 * 属于证书限界上下文（Certificate Bounded Context）。
 * </p>
 */
@Service
@Transactional
public class CertificateApplicationServiceImpl implements CertificateApplicationService {

    private final CertificateDomainService certificateDomainService;
    private final CertificateAssembler certificateAssembler;

    public CertificateApplicationServiceImpl(CertificateDomainService certificateDomainService, CertificateAssembler certificateAssembler) {
        this.certificateDomainService = certificateDomainService;
        this.certificateAssembler = certificateAssembler;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateMetricsResponse getCertificateMetrics() {
        CertificateMetrics metrics = certificateDomainService.getCertificateMetrics();
        return CertificateMetricsResponse.builder()
                .normal(metrics.getNormal())
                .expiringSoon(metrics.getExpiringSoon())
                .expired(metrics.getExpired())
                .build();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse createCertificate(CreateCertificateRequest request, String operator) {
        Certificate certificate = certificateDomainService.createCertificate(
                request.getGlobalUserId(),
                request.getCertType(),
                request.getCertName(),
                request.getCertNo(),
                request.getMajor(),
                request.getIssueAuthority(),
                request.getIssueDate(),
                request.getExpireDate(),
                operator
        );
        return certificateAssembler.toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse getCertificateById(Long certificateId) {
        Certificate certificate = certificateDomainService.getCertificateById(certificateId);
        return certificateAssembler.toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse getCertificateByCertId(String certId) {
        Certificate certificate = certificateDomainService.getCertificateByCertId(certId);
        return certificateAssembler.toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse updateCertificate(Long certificateId, UpdateCertificateRequest request, String operator) {
        Certificate certificate = certificateDomainService.updateCertificate(
                certificateId,
                request.getCertName(),
                request.getCertNo(),
                request.getMajor(),
                request.getIssueAuthority(),
                request.getIssueDate(),
                request.getExpireDate(),
                operator
        );
        return certificateAssembler.toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse renewCertificate(Long certificateId, LocalDate newExpireDate, String operator) {
        Certificate certificate = certificateDomainService.renewCertificate(certificateId, newExpireDate, operator);
        return certificateAssembler.toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse startRenewalProcess(Long certificateId, String operator) {
        Certificate certificate = certificateDomainService.startRenewalProcess(certificateId, operator);
        return certificateAssembler.toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void revokeCertificate(Long certificateId, String operator) {
        certificateDomainService.revokeCertificate(certificateId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markCertificateAsConfiscated(Long certificateId, String operator) {
        certificateDomainService.markCertificateAsConfiscated(certificateId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteCertificate(Long certificateId, String operator) {
        certificateDomainService.deleteCertificate(certificateId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listAllCertificates() {
        List<Certificate> certificates = certificateDomainService.listAllCertificates();
        return certificateAssembler.toResponseList(certificates);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByGlobalUserId(String globalUserId) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByGlobalUserId(globalUserId);
        return certificateAssembler.toResponseList(certificates);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByCertType(String certType) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByCertType(certType);
        return certificateAssembler.toResponseList(certificates);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByStatus(String status) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByStatus(status);
        return certificateAssembler.toResponseList(certificates);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByUserAndType(String globalUserId, String certType) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByUserAndType(globalUserId, certType);
        return certificateAssembler.toResponseList(certificates);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listExpiringSoonCertificates(Integer days) {
        int threshold = (days != null && days > 0) ? days : 30;
        List<Certificate> certificates = certificateDomainService.listExpiringSoonCertificates(threshold);
        return certificateAssembler.toResponseList(certificates);
    }
}
