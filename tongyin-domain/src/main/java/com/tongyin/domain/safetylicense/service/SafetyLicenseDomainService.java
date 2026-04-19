package com.tongyin.domain.safetylicense.service;

import com.tongyin.domain.safetylicense.model.SafetyLicense;
import com.tongyin.domain.safetylicense.repository.SafetyLicenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 安全许可证领域服务
 * <p>
 * 封装安全许可证核心业务规则，包括许可证创建、状态流转、到期预警等。
 * 属于领域层（Domain Layer），协调聚合根与仓储完成跨聚合的业务操作。
 * </p>
 *
 * @author tongyin
 */
@Service
public class SafetyLicenseDomainService {

    /**
     * 安全许可证仓储，用于持久化操作
     */
    private final SafetyLicenseRepository safetyLicenseRepository;

    /**
     * 构造函数，注入安全许可证仓储
     *
     * @param safetyLicenseRepository 安全许可证仓储实例
     */
    public SafetyLicenseDomainService(SafetyLicenseRepository safetyLicenseRepository) {
        this.safetyLicenseRepository = safetyLicenseRepository;
    }

    /**
     * 创建安全许可证
     * <p>
     * 校验许可证编号唯一性，根据有效期自动判定初始状态（若有效期已过则设为"已过期"，否则为"正常"）。
     * 许可范围默认为"建筑施工"。
     * </p>
     *
     * @param companyId     关联公司ID
     * @param licenseNo     许可证编号
     * @param issueAuthority 发证机关
     * @param validFrom     有效期起始日期
     * @param validTo       有效期截止日期
     * @param permitScope   许可范围，可为null，默认为"建筑施工"
     * @param createdBy     创建人
     * @return 创建成功的许可证领域对象
     * @throws IllegalArgumentException 若许可证编号已存在
     */
    public SafetyLicense createSafetyLicense(Long companyId, String licenseNo, String issueAuthority,
                                              LocalDate validFrom, LocalDate validTo, String permitScope,
                                              String createdBy) {
        if (safetyLicenseRepository.existsByLicenseNo(licenseNo)) {
            throw new IllegalArgumentException("许可证编号已存在");
        }

        String initialStatus = "正常";
        if (validTo != null && validTo.isBefore(LocalDate.now())) {
            initialStatus = "已过期";
        }

        SafetyLicense safetyLicense = SafetyLicense.builder()
                .companyId(companyId)
                .licenseNo(licenseNo)
                .issueAuthority(issueAuthority)
                .licenseStatus(initialStatus)
                .validFrom(validFrom)
                .validTo(validTo)
                .permitScope(permitScope != null ? permitScope : "建筑施工")
                .createdBy(createdBy)
                .createDateTime(LocalDateTime.now())
                .lastUpdateBy(createdBy)
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();

        return safetyLicenseRepository.save(safetyLicense);
    }

    /**
     * 根据主键ID获取安全许可证
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @return 安全许可证领域对象
     * @throws IllegalArgumentException 若许可证不存在
     */
    public SafetyLicense getSafetyLicenseById(Long safetyLicenseId) {
        return safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
    }

    /**
     * 根据许可证编号获取安全许可证
     *
     * @param licenseNo 许可证编号
     * @return 安全许可证领域对象
     * @throws IllegalArgumentException 若许可证不存在
     */
    public SafetyLicense getSafetyLicenseByLicenseNo(String licenseNo) {
        return safetyLicenseRepository.findByLicenseNo(licenseNo)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
    }

    /**
     * 更新安全许可证基本信息
     * <p>
     * 支持更新许可证编号、发证机关、有效期、许可范围等信息。
     * 若修改了许可证编号，会校验新编号的唯一性。
     * 更新后会自动检查并更新过期状态。
     * </p>
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param licenseNo       许可证编号
     * @param issueAuthority  发证机关
     * @param validFrom       有效期起始日期
     * @param validTo         有效期截止日期
     * @param permitScope     许可范围
     * @param lastUpdateBy    最后更新人
     * @return 更新后的许可证领域对象
     * @throws IllegalArgumentException 若许可证不存在或新编号已被占用
     */
    public SafetyLicense updateSafetyLicense(Long safetyLicenseId, String licenseNo, String issueAuthority,
                                              LocalDate validFrom, LocalDate validTo, String permitScope,
                                              String lastUpdateBy) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));

        if (!license.getLicenseNo().equals(licenseNo) && safetyLicenseRepository.existsByLicenseNo(licenseNo)) {
            throw new IllegalArgumentException("许可证编号已存在");
        }

        license.updateBasicInfo(licenseNo, issueAuthority, validFrom, validTo, permitScope);
        license.checkAndUpdateExpiration();
        license.setLastUpdateBy(lastUpdateBy);
        return safetyLicenseRepository.save(license);
    }

    /**
     * 更新许可证状态
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param newStatus       新状态值
     * @param lastUpdateBy    最后更新人
     * @return 更新后的许可证领域对象
     * @throws IllegalArgumentException 若许可证不存在
     */
    public SafetyLicense updateLicenseStatus(Long safetyLicenseId, String newStatus, String lastUpdateBy) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));

        license.updateLicenseStatus(newStatus);
        license.setLastUpdateBy(lastUpdateBy);
        return safetyLicenseRepository.save(license);
    }

    /**
     * 将指定许可证标记为"已过期"状态
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 若许可证不存在
     */
    public void markAsExpired(Long safetyLicenseId, String lastUpdateBy) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
        license.markAsExpired();
        license.setLastUpdateBy(lastUpdateBy);
        safetyLicenseRepository.save(license);
    }

    /**
     * 将指定许可证标记为"被吊销"状态
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 若许可证不存在
     */
    public void markAsRevoked(Long safetyLicenseId, String lastUpdateBy) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
        license.markAsRevoked();
        license.setLastUpdateBy(lastUpdateBy);
        safetyLicenseRepository.save(license);
    }

    /**
     * 将指定许可证标记为"延期中"状态
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 若许可证不存在
     */
    public void markAsExtending(Long safetyLicenseId, String lastUpdateBy) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
        license.markAsExtending();
        license.setLastUpdateBy(lastUpdateBy);
        safetyLicenseRepository.save(license);
    }

    /**
     * 将指定许可证标记为"正常"状态
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param lastUpdateBy    最后更新人
     * @throws IllegalArgumentException 若许可证不存在
     */
    public void markAsNormal(Long safetyLicenseId, String lastUpdateBy) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
        license.markAsNormal();
        license.setLastUpdateBy(lastUpdateBy);
        safetyLicenseRepository.save(license);
    }

    /**
     * 删除安全许可证（逻辑删除）
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @throws IllegalArgumentException 若许可证不存在
     */
    public void deleteSafetyLicense(Long safetyLicenseId) {
        SafetyLicense license = safetyLicenseRepository.findById(safetyLicenseId)
                .orElseThrow(() -> new IllegalArgumentException("安全许可证不存在"));
        license.markAsDeleted();
        safetyLicenseRepository.save(license);
    }

    /**
     * 查询所有安全许可证
     *
     * @return 安全许可证列表
     */
    public List<SafetyLicense> listAllSafetyLicenses() {
        return safetyLicenseRepository.findAll();
    }

    /**
     * 根据公司ID查询该企业下的所有安全许可证
     *
     * @param companyId 公司ID
     * @return 该公司下的安全许可证列表
     */
    public List<SafetyLicense> listSafetyLicensesByCompanyId(Long companyId) {
        return safetyLicenseRepository.findByCompanyId(companyId);
    }

    /**
     * 根据许可证状态查询安全许可证
     *
     * @param licenseStatus 许可证状态
     * @return 符合状态条件的许可证列表
     */
    public List<SafetyLicense> listSafetyLicensesByStatus(String licenseStatus) {
        return safetyLicenseRepository.findByLicenseStatus(licenseStatus);
    }

    /**
     * 查询所有已过期的安全许可证
     *
     * @return 已过期的许可证列表
     */
    public List<SafetyLicense> listExpiredSafetyLicenses() {
        return safetyLicenseRepository.findByValidToBefore(LocalDate.now());
    }

    /**
     * 查询指定天数内即将到期的安全许可证
     *
     * @param days 预警天数，查询从今天起至今天+days天内到期的许可证
     * @return 即将到期的许可证列表
     */
    public List<SafetyLicense> listExpiringSoonSafetyLicenses(int days) {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(days);
        return safetyLicenseRepository.findByValidToBetween(today, endDate);
    }

    /**
     * 批量检查并标记过期的许可证
     * <p>
     * 查询所有有效期已过的许可证，将其中处于正常状态的标记为"已过期"。
     * 通常由定时任务调用，用于自动更新过期状态。
     * </p>
     */
    public void checkAndMarkExpiredLicenses() {
        List<SafetyLicense> licenses = safetyLicenseRepository.findByValidToBefore(LocalDate.now());
        for (SafetyLicense license : licenses) {
            if (license.isNormal()) {
                license.markAsExpired();
                safetyLicenseRepository.save(license);
            }
        }
    }
}
