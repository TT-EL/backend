package com.tongyin.domain.certificate.service;

import com.tongyin.domain.certificate.model.Certificate;
import com.tongyin.domain.certificate.model.CertificateMetrics;
import com.tongyin.domain.certificate.repository.CertificateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * 证书领域服务。
 * <p>
 * 封装证书创建、续期、注销、到期预警等核心业务规则。
 * 负责协调证书聚合根与仓储之间的交互，执行跨聚合或不适合放在聚合根内部的业务逻辑。
 * </p>
 * <p>
 * DDD角色：领域服务（Domain Service），属于证书限界上下文（Certificate Bounded Context）。
 * </p>
 */
@Service
public class CertificateDomainService {

    private final CertificateRepository certificateRepository;

    /**
     * 构造函数，注入证书仓储。
     *
     * @param certificateRepository 证书仓储接口
     */
    public CertificateDomainService(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    /**
     * 获取证书状态统计指标。
     *
     * @return 证书状态统计值对象
     */
    public CertificateMetrics getCertificateMetrics() {
        return certificateRepository.getMetrics();
    }

    /**
     * 创建新证书。
     * <p>
     * 生成证书唯一标识UUID，初始化证书状态为"正常"，设置审计字段并持久化。
     * </p>
     *
     * @param globalUserId   关联人员全局ID
     * @param certType       证书大类：注册类、职称类、岗位类、特种作业类
     * @param certName       证书名称，如一级建造师
     * @param certNo         证书编号/注册号
     * @param major          注册专业，如建筑工程
     * @param issueAuthority 发证机关
     * @param issueDate      发证日期
     * @param expireDate     有效期至
     * @param createdBy      创建人
     * @return 创建成功后的证书聚合根
     */
    public Certificate createCertificate(String globalUserId, String certType, String certName,
                                          String certNo, String major, String issueAuthority,
                                          LocalDate issueDate, LocalDate expireDate, String createdBy) {
        Certificate certificate = Certificate.builder()
                .certId(UUID.randomUUID().toString())
                .globalUserId(globalUserId)
                .certType(certType)
                .certName(certName)
                .certNo(certNo)
                .major(major)
                .issueAuthority(issueAuthority)
                .issueDate(issueDate)
                .expireDate(expireDate)
                .status("正常")
                .createdBy(createdBy)
                .createDateTime(LocalDateTime.now())
                .lastUpdateBy(createdBy)
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();

        return certificateRepository.save(certificate);
    }

    /**
     * 根据技术主键查询证书。
     *
     * @param certificateId 证书技术主键
     * @return 证书聚合根
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public Certificate getCertificateById(Long certificateId) {
        return certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));
    }

    /**
     * 根据证书唯一标识UUID查询证书。
     *
     * @param certId 证书唯一标识UUID
     * @return 证书聚合根
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public Certificate getCertificateByCertId(String certId) {
        return certificateRepository.findByCertId(certId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));
    }

    /**
     * 更新证书基本信息。
     * <p>
     * 校验证书是否存在及是否已被删除，通过校验后更新证书的基本信息字段。
     * </p>
     *
     * @param certificateId 证书技术主键
     * @param certName      证书名称
     * @param certNo        证书编号/注册号
     * @param major         注册专业
     * @param issueAuthority 发证机关
     * @param issueDate     发证日期
     * @param expireDate    有效期至
     * @param lastUpdateBy  最后更新人
     * @return 更新后的证书聚合根
     * @throws IllegalArgumentException 证书不存在或已删除时抛出
     */
    public Certificate updateCertificate(Long certificateId, String certName, String certNo,
                                          String major, String issueAuthority, LocalDate issueDate,
                                          LocalDate expireDate, String lastUpdateBy) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));

        if ("Y".equals(certificate.getDeleteFlag())) {
            throw new IllegalArgumentException("证书已删除");
        }

        certificate.updateBasicInfo(certName, certNo, major, issueAuthority, issueDate, expireDate);
        certificate.setLastUpdateBy(lastUpdateBy);
        return certificateRepository.save(certificate);
    }

    /**
     * 续期证书。
     * <p>
     * 将证书状态恢复为"正常"并设置新的有效期，适用于续期审批通过后的操作。
     * </p>
     *
     * @param certificateId 证书技术主键
     * @param newExpireDate 新的有效期截止日期
     * @param operator      操作人
     * @return 续期后的证书聚合根
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public Certificate renewCertificate(Long certificateId, LocalDate newExpireDate, String operator) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));

        certificate.renew(newExpireDate);
        certificate.setLastUpdateBy(operator);
        return certificateRepository.save(certificate);
    }

    /**
     * 开始证书续期流程。
     * <p>
     * 将证书状态变更为"延续中"，表示持证人员已提交续期申请。
     * </p>
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     * @return 状态变更后的证书聚合根
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public Certificate startRenewalProcess(Long certificateId, String operator) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));

        certificate.startRenewal();
        certificate.setLastUpdateBy(operator);
        return certificateRepository.save(certificate);
    }

    /**
     * 注销证书。
     * <p>
     * 将证书状态变更为"注销"，证书不再有效。
     * </p>
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public void revokeCertificate(Long certificateId, String operator) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));

        certificate.revoke();
        certificate.setLastUpdateBy(operator);
        certificateRepository.save(certificate);
    }

    /**
     * 标记证书为被扣证状态。
     * <p>
     * 通常因违规操作被主管部门暂扣证书时使用。
     * </p>
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public void markCertificateAsConfiscated(Long certificateId, String operator) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));

        certificate.markAsConfiscated();
        certificate.setLastUpdateBy(operator);
        certificateRepository.save(certificate);
    }

    /**
     * 删除证书（逻辑删除）。
     *
     * @param certificateId 证书技术主键
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public void deleteCertificate(Long certificateId) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));
        certificate.markAsDeleted();
        certificateRepository.save(certificate);
    }

    /**
     * 查询所有证书列表。
     *
     * @return 全部证书聚合根列表
     */
    public List<Certificate> listAllCertificates() {
        return certificateRepository.findAll();
    }

    /**
     * 根据人员全局ID查询其持有的证书列表。
     *
     * @param globalUserId 人员全局ID
     * @return 该人员名下的证书聚合根列表
     */
    public List<Certificate> listCertificatesByGlobalUserId(String globalUserId) {
        return certificateRepository.findByGlobalUserId(globalUserId);
    }

    /**
     * 根据证书大类查询证书列表。
     *
     * @param certType 证书大类
     * @return 符合条件的证书聚合根列表
     */
    public List<Certificate> listCertificatesByCertType(String certType) {
        return certificateRepository.findByCertType(certType);
    }

    /**
     * 根据证书状态查询证书列表。
     *
     * @param status 证书状态
     * @return 符合条件的证书聚合根列表
     */
    public List<Certificate> listCertificatesByStatus(String status) {
        return certificateRepository.findByStatus(status);
    }

    /**
     * 根据人员全局ID和证书大类联合查询证书列表。
     *
     * @param globalUserId 人员全局ID
     * @param certType     证书大类
     * @return 符合条件的证书聚合根列表
     */
    public List<Certificate> listCertificatesByUserAndType(String globalUserId, String certType) {
        return certificateRepository.findByGlobalUserIdAndCertType(globalUserId, certType);
    }

    /**
     * 查询即将到期的证书列表，用于到期预警。
     *
     * @param days 距离到期日的天数阈值
     * @return 即将到期的证书聚合根列表
     */
    public List<Certificate> listExpiringSoonCertificates(int days) {
        return certificateRepository.findExpiringSoon(days);
    }

    /**
     * 检查证书是否已过期且仍处于正常状态。
     * <p>
     * 用于发现已过期但状态尚未变更的异常证书，触发后续处理流程。
     * </p>
     *
     * @param certificateId 证书技术主键
     * @return 如果证书已过期且状态仍为正常返回true，否则返回false
     * @throws IllegalArgumentException 证书不存在时抛出
     */
    public boolean checkAndMarkExpired(Long certificateId) {
        Certificate certificate = certificateRepository.findById(certificateId)
                .orElseThrow(() -> new IllegalArgumentException("证书不存在"));

        if (certificate.isExpired() && certificate.isNormal()) {
            return true;
        }
        return false;
    }
}
