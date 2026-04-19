package com.tongyin.application.certificate.service.impl;

import com.tongyin.application.certificate.dto.CertificateMetricsResponse;
import com.tongyin.application.certificate.dto.CertificateResponse;
import com.tongyin.application.certificate.dto.CreateCertificateRequest;
import com.tongyin.application.certificate.dto.UpdateCertificateRequest;
import com.tongyin.application.certificate.service.CertificateApplicationService;
import com.tongyin.domain.certificate.model.Certificate;
import com.tongyin.domain.certificate.model.CertificateMetrics;
import com.tongyin.domain.certificate.service.CertificateDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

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

    /**
     * 构造函数，注入证书领域服务。
     *
     * @param certificateDomainService 证书领域服务
     */
    public CertificateApplicationServiceImpl(CertificateDomainService certificateDomainService) {
        this.certificateDomainService = certificateDomainService;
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
        return toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse getCertificateById(Long certificateId) {
        Certificate certificate = certificateDomainService.getCertificateById(certificateId);
        return toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse getCertificateByCertId(String certId) {
        Certificate certificate = certificateDomainService.getCertificateByCertId(certId);
        return toResponse(certificate);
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
        return toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse renewCertificate(Long certificateId, LocalDate newExpireDate, String operator) {
        Certificate certificate = certificateDomainService.renewCertificate(certificateId, newExpireDate, operator);
        return toResponse(certificate);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateResponse startRenewalProcess(Long certificateId, String operator) {
        Certificate certificate = certificateDomainService.startRenewalProcess(certificateId, operator);
        return toResponse(certificate);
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
        return certificates.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByGlobalUserId(String globalUserId) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByGlobalUserId(globalUserId);
        return certificates.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByCertType(String certType) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByCertType(certType);
        return certificates.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByStatus(String status) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByStatus(status);
        return certificates.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listCertificatesByUserAndType(String globalUserId, String certType) {
        List<Certificate> certificates = certificateDomainService.listCertificatesByUserAndType(globalUserId, certType);
        return certificates.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<CertificateResponse> listExpiringSoonCertificates(Integer days) {
        int threshold = (days != null && days > 0) ? days : 30;
        List<Certificate> certificates = certificateDomainService.listExpiringSoonCertificates(threshold);
        return certificates.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 将领域模型证书对象转换为应用层响应DTO。
     * <p>
     * 同时计算证书的过期状态和即将过期状态（30天内），
     * 附加到响应DTO中供前端展示使用。
     * </p>
     *
     * @param certificate 证书领域模型
     * @return 证书响应DTO
     */
    private CertificateResponse toResponse(Certificate certificate) {
        return CertificateResponse.builder()
                .certificateId(certificate.getCertificateId())
                .certId(certificate.getCertId())
                .globalUserId(certificate.getGlobalUserId())
                .certType(certificate.getCertType())
                .certName(certificate.getCertName())
                .certNo(certificate.getCertNo())
                .major(certificate.getMajor())
                .issueAuthority(certificate.getIssueAuthority())
                .issueDate(certificate.getIssueDate())
                .expireDate(certificate.getExpireDate())
                .status(certificate.getStatus())
                .expired(certificate.isExpired())
                .expiringSoon(certificate.isExpiringSoon(30))
                .createdBy(certificate.getCreatedBy())
                .createDateTime(certificate.getCreateDateTime())
                .lastUpdateBy(certificate.getLastUpdateBy())
                .lastUpdateDateTime(certificate.getLastUpdateDateTime())
                .description(certificate.getDescription())
                .build();
    }
}
