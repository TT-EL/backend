package com.tongyin.domain.qualification.service;

import com.tongyin.domain.qualification.model.Qualification;
import com.tongyin.domain.qualification.repository.QualificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 资质领域服务，封装资质创建、状态流转和有效期管理等核心业务规则。
 * <p>
 * 在DDD中承担跨聚合或复杂业务逻辑的编排职责，确保资质的唯一性约束、
 * 状态流转合法性和有效期自动检测等核心不变量。
 * </p>
 */
@Service
public class QualificationDomainService {

    private final QualificationRepository qualificationRepository;

    /**
     * 构造函数，注入资质仓储。
     *
     * @param qualificationRepository 资质仓储接口
     */
    public QualificationDomainService(QualificationRepository qualificationRepository) {
        this.qualificationRepository = qualificationRepository;
    }

    /**
     * 创建新的资质聚合根。
     * 校验证书编号唯一性，若有效期截止日期已过则自动标记为"已逾期"状态。
     *
     * @param companyId      关联公司ID
     * @param certNo         证书编号
     * @param certScope      资质范围
     * @param issueAuthority 发证机关
     * @param validFrom      有效期起始日期
     * @param validTo        有效期截止日期
     * @param certStatus     初始证书状态，为空时默认为"正常"
     * @param createdBy      创建人
     * @return 创建成功的资质聚合根
     * @throws IllegalArgumentException 当证书编号已存在时抛出
     */
    public Qualification createQualification(Long companyId, String certNo, String certScope,
                                              String issueAuthority, LocalDate validFrom, 
                                              LocalDate validTo, String certStatus, String createdBy) {
        if (qualificationRepository.existsByCertNo(certNo)) {
            throw new IllegalArgumentException("证书编号已存在");
        }

        String status = certStatus;
        if (status == null || status.isBlank()) {
            status = Qualification.STATUS_NORMAL;
        }

        if (validTo != null && LocalDate.now().isAfter(validTo)) {
            status = Qualification.STATUS_EXPIRED;
        }

        Qualification qualification = Qualification.builder()
                .companyId(companyId)
                .certNo(certNo)
                .certScope(certScope)
                .issueAuthority(issueAuthority)
                .validFrom(validFrom)
                .validTo(validTo)
                .certStatus(status)
                .createdBy(createdBy)
                .createDateTime(LocalDateTime.now())
                .lastUpdateBy(createdBy)
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();

        return qualificationRepository.save(qualification);
    }

    /**
     * 根据资质ID查询资质聚合根。
     *
     * @param qualificationId 资质主键ID
     * @return 资质聚合根
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public Qualification getQualificationById(Long qualificationId) {
        return qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));
    }

    /**
     * 根据证书编号查询资质聚合根。
     *
     * @param certNo 证书编号
     * @return 资质聚合根
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public Qualification getQualificationByCertNo(String certNo) {
        return qualificationRepository.findByCertNo(certNo)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));
    }

    /**
     * 更新资质证书的基本信息（资质范围、发证机关、有效期）。
     *
     * @param qualificationId 资质主键ID
     * @param certScope       新的资质范围
     * @param issueAuthority  新的发证机关
     * @param validFrom       新的有效期起始日期
     * @param validTo         新的有效期截止日期
     * @param lastUpdateBy    最后更新人
     * @return 更新后的资质聚合根
     * @throws IllegalArgumentException 当资质不存在或已删除时抛出
     */
    public Qualification updateQualification(Long qualificationId, String certScope, 
                                              String issueAuthority, LocalDate validFrom, 
                                              LocalDate validTo, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        if ("Y".equals(qualification.getDeleteFlag())) {
            throw new IllegalArgumentException("资质已删除");
        }

        qualification.updateBasicInfo(certScope, issueAuthority, validFrom, validTo);
        qualification.setLastUpdateBy(lastUpdateBy);
        return qualificationRepository.save(qualification);
    }

    /**
     * 更新资质证书状态。
     *
     * @param qualificationId 资质主键ID
     * @param newStatus       目标证书状态
     * @param lastUpdateBy    最后更新人
     * @return 更新后的资质聚合根
     * @throws IllegalArgumentException 当资质不存在或已删除时抛出
     */
    public Qualification updateCertStatus(Long qualificationId, String newStatus, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        if ("Y".equals(qualification.getDeleteFlag())) {
            throw new IllegalArgumentException("资质已删除");
        }

        qualification.updateCertStatus(newStatus);
        qualification.setLastUpdateBy(lastUpdateBy);
        return qualificationRepository.save(qualification);
    }

    /**
     * 将指定资质标记为"已逾期"状态。
     *
     * @param qualificationId 资质主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public void markAsExpired(Long qualificationId, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        qualification.markAsExpired();
        qualification.setLastUpdateBy(lastUpdateBy);
        qualificationRepository.save(qualification);
    }

    /**
     * 将指定资质标记为"注销"状态。
     *
     * @param qualificationId 资质主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public void markAsCancelled(Long qualificationId, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        qualification.markAsCancelled();
        qualification.setLastUpdateBy(lastUpdateBy);
        qualificationRepository.save(qualification);
    }

    /**
     * 将指定资质标记为"变更中"状态，启动变更流程。
     *
     * @param qualificationId 资质主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public void startChange(Long qualificationId, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        qualification.startChange();
        qualification.setLastUpdateBy(lastUpdateBy);
        qualificationRepository.save(qualification);
    }

    /**
     * 完成变更流程，将指定资质恢复为"正常"状态。
     *
     * @param qualificationId 资质主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public void completeChange(Long qualificationId, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        qualification.completeChange();
        qualification.setLastUpdateBy(lastUpdateBy);
        qualificationRepository.save(qualification);
    }

    /**
     * 逻辑删除指定资质。
     *
     * @param qualificationId 资质主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 当资质不存在时抛出
     */
    public void deleteQualification(Long qualificationId, String lastUpdateBy) {
        Qualification qualification = qualificationRepository.findById(qualificationId)
                .orElseThrow(() -> new IllegalArgumentException("资质不存在"));

        qualification.markAsDeleted();
        qualification.setLastUpdateBy(lastUpdateBy);
        qualificationRepository.save(qualification);
    }

    /**
     * 查询所有资质聚合根。
     *
     * @return 资质聚合根列表
     */
    public List<Qualification> listAllQualifications() {
        return qualificationRepository.findAll();
    }

    /**
     * 根据公司ID查询其下所有资质聚合根。
     *
     * @param companyId 公司ID
     * @return 该公司下的资质聚合根列表
     */
    public List<Qualification> listQualificationsByCompanyId(Long companyId) {
        return qualificationRepository.findByCompanyId(companyId);
    }

    /**
     * 根据证书状态查询资质聚合根。
     *
     * @param certStatus 证书状态
     * @return 符合状态的资质聚合根列表
     */
    public List<Qualification> listQualificationsByStatus(String certStatus) {
        return qualificationRepository.findByCertStatus(certStatus);
    }

    /**
     * 根据公司ID和证书状态联合查询资质聚合根。
     *
     * @param companyId  公司ID
     * @param certStatus 证书状态
     * @return 符合条件的资质聚合根列表
     */
    public List<Qualification> listQualificationsByCompanyIdAndStatus(Long companyId, String certStatus) {
        return qualificationRepository.findByCompanyIdAndCertStatus(companyId, certStatus);
    }

    /**
     * 批量检测并标记所有已过期但状态仍为"正常"的资质。
     * 遍历全量资质数据，将满足过期条件且当前为正常状态的记录自动标记为"已逾期"。
     */
    public void checkAndMarkExpiredQualifications() {
        List<Qualification> allQualifications = qualificationRepository.findAll();
        for (Qualification qualification : allQualifications) {
            if (qualification.isExpired() && qualification.isNormal()) {
                qualification.markAsExpired();
                qualificationRepository.save(qualification);
            }
        }
    }
}
