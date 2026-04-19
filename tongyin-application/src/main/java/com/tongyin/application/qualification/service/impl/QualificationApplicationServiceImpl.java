package com.tongyin.application.qualification.service.impl;

import com.tongyin.application.qualification.dto.CreateQualificationRequest;
import com.tongyin.application.qualification.dto.QualificationResponse;
import com.tongyin.application.qualification.dto.UpdateQualificationRequest;
import com.tongyin.application.qualification.service.QualificationApplicationService;
import com.tongyin.domain.qualification.model.Qualification;
import com.tongyin.domain.qualification.service.QualificationDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 资质应用服务实现，编排资质CRUD和状态管理业务流程。
 * <p>
 * 作为应用层的核心实现，负责将外部请求委托给领域服务处理，
 * 并将领域模型转换为应用层DTO返回给调用方。所有写操作均在事务中执行。
 * </p>
 */
@Service
@Transactional
public class QualificationApplicationServiceImpl implements QualificationApplicationService {

    private final QualificationDomainService qualificationDomainService;

    /**
     * 构造函数，注入资质领域服务。
     *
     * @param qualificationDomainService 资质领域服务
     */
    public QualificationApplicationServiceImpl(QualificationDomainService qualificationDomainService) {
        this.qualificationDomainService = qualificationDomainService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QualificationResponse createQualification(CreateQualificationRequest request, String operator) {
        Qualification qualification = qualificationDomainService.createQualification(
                request.getCompanyId(),
                request.getCertNo(),
                request.getCertScope(),
                request.getIssueAuthority(),
                request.getValidFrom(),
                request.getValidTo(),
                request.getCertStatus(),
                operator
        );
        return toResponse(qualification);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QualificationResponse getQualificationById(Long qualificationId) {
        Qualification qualification = qualificationDomainService.getQualificationById(qualificationId);
        return toResponse(qualification);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QualificationResponse getQualificationByCertNo(String certNo) {
        Qualification qualification = qualificationDomainService.getQualificationByCertNo(certNo);
        return toResponse(qualification);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QualificationResponse updateQualification(Long qualificationId, UpdateQualificationRequest request, String operator) {
        Qualification qualification = qualificationDomainService.updateQualification(
                qualificationId,
                request.getCertScope(),
                request.getIssueAuthority(),
                request.getValidFrom(),
                request.getValidTo(),
                operator
        );
        
        if (request.getCertStatus() != null && !request.getCertStatus().isBlank()) {
            qualification = qualificationDomainService.updateCertStatus(
                    qualificationId,
                    request.getCertStatus(),
                    operator
            );
        }
        
        return toResponse(qualification);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QualificationResponse updateCertStatus(Long qualificationId, String certStatus, String operator) {
        Qualification qualification = qualificationDomainService.updateCertStatus(qualificationId, certStatus, operator);
        return toResponse(qualification);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markAsExpired(Long qualificationId, String operator) {
        qualificationDomainService.markAsExpired(qualificationId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void markAsCancelled(Long qualificationId, String operator) {
        qualificationDomainService.markAsCancelled(qualificationId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void startChange(Long qualificationId, String operator) {
        qualificationDomainService.startChange(qualificationId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void completeChange(Long qualificationId, String operator) {
        qualificationDomainService.completeChange(qualificationId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteQualification(Long qualificationId, String operator) {
        qualificationDomainService.deleteQualification(qualificationId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<QualificationResponse> listAllQualifications() {
        List<Qualification> qualifications = qualificationDomainService.listAllQualifications();
        return qualifications.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<QualificationResponse> listQualificationsByCompanyId(Long companyId) {
        List<Qualification> qualifications = qualificationDomainService.listQualificationsByCompanyId(companyId);
        return qualifications.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<QualificationResponse> listQualificationsByStatus(String certStatus) {
        List<Qualification> qualifications = qualificationDomainService.listQualificationsByStatus(certStatus);
        return qualifications.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<QualificationResponse> listQualificationsByCompanyIdAndStatus(Long companyId, String certStatus) {
        List<Qualification> qualifications = qualificationDomainService.listQualificationsByCompanyIdAndStatus(companyId, certStatus);
        return qualifications.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 将领域模型转换为应用层响应DTO。
     *
     * @param qualification 资质领域模型
     * @return 资质响应DTO
     */
    private QualificationResponse toResponse(Qualification qualification) {
        return QualificationResponse.builder()
                .qualificationId(qualification.getQualificationId())
                .companyId(qualification.getCompanyId())
                .certNo(qualification.getCertNo())
                .certScope(qualification.getCertScope())
                .issueAuthority(qualification.getIssueAuthority())
                .validFrom(qualification.getValidFrom())
                .validTo(qualification.getValidTo())
                .certStatus(qualification.getCertStatus())
                .expired(qualification.isExpired())
                .createdBy(qualification.getCreatedBy())
                .createDateTime(qualification.getCreateDateTime())
                .lastUpdateBy(qualification.getLastUpdateBy())
                .lastUpdateDateTime(qualification.getLastUpdateDateTime())
                .description(qualification.getDescription())
                .build();
    }
}
