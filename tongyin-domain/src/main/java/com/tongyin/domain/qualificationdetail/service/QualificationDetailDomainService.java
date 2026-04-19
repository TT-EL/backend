package com.tongyin.domain.qualificationdetail.service;

import com.tongyin.domain.qualificationdetail.model.QualificationDetail;
import com.tongyin.domain.qualificationdetail.repository.QualificationDetailRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 资质明细领域服务
 * <p>
 * 封装资质明细的核心业务规则，包括创建、主项管理、更新和删除等操作。
 * 属于DDD领域层，负责跨聚合的业务编排与业务规则校验。
 * </p>
 */
@Service
public class QualificationDetailDomainService {

    private final QualificationDetailRepository repository;

    /**
     * 构造函数，注入资质明细仓储
     *
     * @param repository 资质明细仓储接口
     */
    public QualificationDetailDomainService(QualificationDetailRepository repository) {
        this.repository = repository;
    }

    /**
     * 创建资质明细
     * <p>
     * 校验同一资质证书下是否存在相同序列和专业的明细，若存在则抛出异常。
     * 若新明细为主项，则自动将同序列下的原主项降为非主项。
     * </p>
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @param levelCode       资质级别编码
     * @param specCode        资质类别/专业
     * @param isPrimary       是否为主项（Y/N）
     * @param createdBy       创建人
     * @return 创建成功的资质明细实体
     * @throws IllegalArgumentException 当资质明细已存在时抛出
     */
    public QualificationDetail create(Long qualificationId, String seqCode, String levelCode,
                                       String specCode, String isPrimary, String createdBy) {
        if (repository.existsByQualificationIdAndSeqCodeAndSpecCode(qualificationId, seqCode, specCode)) {
            throw new IllegalArgumentException("该资质明细已存在");
        }

        if ("Y".equals(isPrimary)) {
            repository.findPrimaryByQualificationId(qualificationId)
                    .filter(d -> d.getSeqCode().equals(seqCode))
                    .ifPresent(existingPrimary -> {
                        existingPrimary.setAsNonPrimary();
                        existingPrimary.setLastUpdateBy(createdBy);
                        repository.save(existingPrimary);
                    });
        }

        QualificationDetail detail = QualificationDetail.builder()
                .qualificationId(qualificationId)
                .seqCode(seqCode)
                .levelCode(levelCode)
                .specCode(specCode)
                .isPrimary(isPrimary != null ? isPrimary : "N")
                .createdBy(createdBy)
                .createDateTime(LocalDateTime.now())
                .lastUpdateBy(createdBy)
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();

        return repository.save(detail);
    }

    /**
     * 根据ID获取资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @return 资质明细实体
     * @throws IllegalArgumentException 当资质明细不存在时抛出
     */
    public QualificationDetail getById(Long qualificationDetailId) {
        return repository.findById(qualificationDetailId)
                .orElseThrow(() -> new IllegalArgumentException("资质明细不存在"));
    }

    /**
     * 根据资质证书ID查询其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 资质明细列表
     */
    public List<QualificationDetail> listByQualificationId(Long qualificationId) {
        return repository.findByQualificationId(qualificationId);
    }

    /**
     * 根据资质序列查询资质明细
     *
     * @param seqCode 资质序列编码（A/B/C）
     * @return 匹配的资质明细列表
     */
    public List<QualificationDetail> listBySeqCode(String seqCode) {
        return repository.findBySeqCode(seqCode);
    }

    /**
     * 根据资质级别查询资质明细
     *
     * @param levelCode 资质级别编码（0/1/2/3）
     * @return 匹配的资质明细列表
     */
    public List<QualificationDetail> listByLevelCode(String levelCode) {
        return repository.findByLevelCode(levelCode);
    }

    /**
     * 根据资质证书ID和资质序列联合查询资质明细
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @return 匹配的资质明细列表
     */
    public List<QualificationDetail> listByQualificationIdAndSeqCode(Long qualificationId, String seqCode) {
        return repository.findByQualificationIdAndSeqCode(qualificationId, seqCode);
    }

    /**
     * 更新资质明细信息
     * <p>
     * 仅更新非空参数。若将明细设为主项，则自动将同序列下的原主项降为非主项。
     * 已删除的明细不允许更新。
     * </p>
     *
     * @param qualificationDetailId 待更新的资质明细ID
     * @param seqCode               新的资质序列编码，为null则不更新
     * @param levelCode             新的资质级别编码，为null则不更新
     * @param specCode              新的资质类别/专业，为null则不更新
     * @param isPrimary             新的主项标志，为null则不更新
     * @param lastUpdateBy          最后更新人
     * @return 更新后的资质明细实体
     * @throws IllegalArgumentException 当资质明细不存在或已被删除时抛出
     */
    public QualificationDetail update(Long qualificationDetailId, String seqCode, String levelCode,
                                       String specCode, String isPrimary, String lastUpdateBy) {
        QualificationDetail detail = repository.findById(qualificationDetailId)
                .orElseThrow(() -> new IllegalArgumentException("资质明细不存在"));

        if (detail.isDeleted()) {
            throw new IllegalArgumentException("资质明细已删除");
        }

        if ("Y".equals(isPrimary) && !detail.isPrimary()) {
            repository.findPrimaryByQualificationId(detail.getQualificationId())
                    .filter(d -> d.getSeqCode().equals(seqCode != null ? seqCode : detail.getSeqCode()))
                    .filter(d -> !d.getQualificationDetailId().equals(qualificationDetailId))
                    .ifPresent(existingPrimary -> {
                        existingPrimary.setAsNonPrimary();
                        existingPrimary.setLastUpdateBy(lastUpdateBy);
                        repository.save(existingPrimary);
                    });
        }

        detail.updateDetail(seqCode, levelCode, specCode, isPrimary);
        detail.setLastUpdateBy(lastUpdateBy);
        return repository.save(detail);
    }

    /**
     * 将指定资质明细设为主项
     * <p>
     * 自动将同一资质证书下同序列的原主项降为非主项。
     * </p>
     *
     * @param qualificationDetailId 资质明细ID
     * @param operator              操作人
     * @throws IllegalArgumentException 当资质明细不存在时抛出
     */
    public void setAsPrimary(Long qualificationDetailId, String operator) {
        QualificationDetail detail = getById(qualificationDetailId);

        repository.findPrimaryByQualificationId(detail.getQualificationId())
                .filter(d -> d.getSeqCode().equals(detail.getSeqCode()))
                .filter(d -> !d.getQualificationDetailId().equals(qualificationDetailId))
                .ifPresent(existingPrimary -> {
                    existingPrimary.setAsNonPrimary();
                    existingPrimary.setLastUpdateBy(operator);
                    repository.save(existingPrimary);
                });

        detail.setAsPrimary();
        detail.setLastUpdateBy(operator);
        repository.save(detail);
    }

    /**
     * 逻辑删除指定资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @param operator              操作人
     * @throws IllegalArgumentException 当资质明细不存在时抛出
     */
    public void delete(Long qualificationDetailId, String operator) {
        QualificationDetail detail = getById(qualificationDetailId);
        detail.markAsDeleted();
        detail.setLastUpdateBy(operator);
        repository.save(detail);
    }

    /**
     * 根据资质证书ID逻辑删除其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     * @param operator        操作人
     */
    public void deleteByQualificationId(Long qualificationId, String operator) {
        List<QualificationDetail> details = repository.findByQualificationId(qualificationId);
        for (QualificationDetail detail : details) {
            detail.markAsDeleted();
            detail.setLastUpdateBy(operator);
            repository.save(detail);
        }
    }

    /**
     * 查询所有资质明细
     *
     * @return 所有资质明细列表
     */
    public List<QualificationDetail> listAll() {
        return repository.findAll();
    }
}
