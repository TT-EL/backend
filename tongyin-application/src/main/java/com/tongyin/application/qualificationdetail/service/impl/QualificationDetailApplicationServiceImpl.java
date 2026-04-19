package com.tongyin.application.qualificationdetail.service.impl;

import com.tongyin.application.qualificationdetail.dto.CreateQualificationDetailRequest;
import com.tongyin.application.qualificationdetail.dto.QualificationDetailResponse;
import com.tongyin.application.qualificationdetail.dto.UpdateQualificationDetailRequest;
import com.tongyin.application.qualificationdetail.service.QualificationDetailApplicationService;
import com.tongyin.domain.qualificationdetail.model.QualificationDetail;
import com.tongyin.domain.qualificationdetail.service.QualificationDetailDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 资质明细应用服务实现
 * <p>
 * 实现资质明细应用服务接口，协调领域服务完成业务操作。
 * 负责请求DTO到领域模型的参数传递，以及领域模型到响应DTO的转换。
 * 使用Spring事务管理确保数据一致性。
 * </p>
 */
@Service
@Transactional
public class QualificationDetailApplicationServiceImpl implements QualificationDetailApplicationService {

    private final QualificationDetailDomainService domainService;

    /**
     * 构造函数，注入资质明细领域服务
     *
     * @param domainService 资质明细领域服务
     */
    public QualificationDetailApplicationServiceImpl(QualificationDetailDomainService domainService) {
        this.domainService = domainService;
    }

    /**
     * 创建资质明细
     *
     * @param request  创建资质明细请求参数
     * @param operator 操作人
     * @return 创建成功的资质明细响应
     */
    @Override
    public QualificationDetailResponse create(CreateQualificationDetailRequest request, String operator) {
        QualificationDetail detail = domainService.create(
                request.getQualificationId(),
                request.getSeqCode(),
                request.getLevelCode(),
                request.getSpecCode(),
                request.getIsPrimary(),
                operator
        );
        return toResponse(detail);
    }

    /**
     * 根据ID查询资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @return 资质明细响应
     */
    @Override
    public QualificationDetailResponse getById(Long qualificationDetailId) {
        QualificationDetail detail = domainService.getById(qualificationDetailId);
        return toResponse(detail);
    }

    /**
     * 更新资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @param request               更新请求参数
     * @param operator              操作人
     * @return 更新后的资质明细响应
     */
    @Override
    public QualificationDetailResponse update(Long qualificationDetailId, UpdateQualificationDetailRequest request, String operator) {
        QualificationDetail detail = domainService.update(
                qualificationDetailId,
                request.getSeqCode(),
                request.getLevelCode(),
                request.getSpecCode(),
                request.getIsPrimary(),
                operator
        );
        return toResponse(detail);
    }

    /**
     * 将指定资质明细设为主项
     *
     * @param qualificationDetailId 资质明细ID
     * @param operator              操作人
     */
    @Override
    public void setAsPrimary(Long qualificationDetailId, String operator) {
        domainService.setAsPrimary(qualificationDetailId, operator);
    }

    /**
     * 逻辑删除指定资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @param operator              操作人
     */
    @Override
    public void delete(Long qualificationDetailId, String operator) {
        domainService.delete(qualificationDetailId, operator);
    }

    /**
     * 根据资质证书ID查询其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 资质明细响应列表
     */
    @Override
    public List<QualificationDetailResponse> listByQualificationId(Long qualificationId) {
        List<QualificationDetail> details = domainService.listByQualificationId(qualificationId);
        return details.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 根据资质序列查询资质明细
     *
     * @param seqCode 资质序列编码
     * @return 资质明细响应列表
     */
    @Override
    public List<QualificationDetailResponse> listBySeqCode(String seqCode) {
        List<QualificationDetail> details = domainService.listBySeqCode(seqCode);
        return details.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 根据资质级别查询资质明细
     *
     * @param levelCode 资质级别编码
     * @return 资质明细响应列表
     */
    @Override
    public List<QualificationDetailResponse> listByLevelCode(String levelCode) {
        List<QualificationDetail> details = domainService.listByLevelCode(levelCode);
        return details.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 根据资质证书ID和资质序列联合查询资质明细
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @return 资质明细响应列表
     */
    @Override
    public List<QualificationDetailResponse> listByQualificationIdAndSeqCode(Long qualificationId, String seqCode) {
        List<QualificationDetail> details = domainService.listByQualificationIdAndSeqCode(qualificationId, seqCode);
        return details.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 查询所有资质明细
     *
     * @return 所有资质明细响应列表
     */
    @Override
    public List<QualificationDetailResponse> listAll() {
        List<QualificationDetail> details = domainService.listAll();
        return details.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 将领域模型转换为响应DTO
     *
     * @param detail 资质明细领域模型
     * @return 资质明细响应DTO
     */
    private QualificationDetailResponse toResponse(QualificationDetail detail) {
        return QualificationDetailResponse.builder()
                .qualificationDetailId(detail.getQualificationDetailId())
                .qualificationId(detail.getQualificationId())
                .seqCode(detail.getSeqCode())
                .seqCodeDesc(detail.getSeqCodeDescription())
                .levelCode(detail.getLevelCode())
                .levelCodeDesc(detail.getLevelCodeDescription())
                .specCode(detail.getSpecCode())
                .isPrimary(detail.getIsPrimary())
                .createdBy(detail.getCreatedBy())
                .createDateTime(detail.getCreateDateTime())
                .lastUpdateBy(detail.getLastUpdateBy())
                .lastUpdateDateTime(detail.getLastUpdateDateTime())
                .description(detail.getDescription())
                .build();
    }
}
