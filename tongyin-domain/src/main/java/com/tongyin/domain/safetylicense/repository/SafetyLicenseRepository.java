package com.tongyin.domain.safetylicense.repository;

import com.tongyin.domain.safetylicense.model.SafetyLicense;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * 安全许可证仓储接口
 * <p>
 * 定义安全许可证聚合根的持久化操作契约，属于领域层（Domain Layer）的防腐层接口。
 * 由基础设施层提供具体实现，实现领域模型与持久化技术的解耦。
 * </p>
 *
 * @author tongyin
 */
public interface SafetyLicenseRepository {

    /**
     * 保存安全许可证
     * <p>
     * 若许可证ID为null则执行新增操作，否则执行更新操作。
     * </p>
     *
     * @param safetyLicense 待保存的安全许可证领域对象
     * @return 保存后的安全许可证领域对象，包含生成的主键等信息
     */
    SafetyLicense save(SafetyLicense safetyLicense);

    /**
     * 根据主键ID查询安全许可证
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @return 包含许可证信息的Optional，若不存在则返回空的Optional
     */
    Optional<SafetyLicense> findById(Long safetyLicenseId);

    /**
     * 根据许可证编号查询安全许可证
     *
     * @param licenseNo 许可证编号，业务唯一标识
     * @return 包含许可证信息的Optional，若不存在则返回空的Optional
     */
    Optional<SafetyLicense> findByLicenseNo(String licenseNo);

    /**
     * 判断指定许可证编号是否已存在
     *
     * @param licenseNo 许可证编号
     * @return true表示该编号已存在，false表示不存在
     */
    boolean existsByLicenseNo(String licenseNo);

    /**
     * 查询所有安全许可证（不含已逻辑删除的记录）
     *
     * @return 安全许可证列表
     */
    List<SafetyLicense> findAll();

    /**
     * 根据公司ID查询该企业下的所有安全许可证
     *
     * @param companyId 公司ID
     * @return 该公司下的安全许可证列表
     */
    List<SafetyLicense> findByCompanyId(Long companyId);

    /**
     * 根据许可证状态查询安全许可证
     *
     * @param licenseStatus 许可证状态，如"正常"、"已过期"、"被吊销"、"延期中"
     * @return 符合状态条件的许可证列表
     */
    List<SafetyLicense> findByLicenseStatus(String licenseStatus);

    /**
     * 查询有效期截止日期在指定日期之前的安全许可证（即已过期的许可证）
     *
     * @param date 截止日期阈值
     * @return 有效期在该日期之前的许可证列表
     */
    List<SafetyLicense> findByValidToBefore(LocalDate date);

    /**
     * 查询有效期截止日期在指定日期区间内的安全许可证（即即将到期的许可证）
     *
     * @param startDate 区间起始日期（含）
     * @param endDate   区间结束日期（含）
     * @return 有效期在指定区间内的许可证列表
     */
    List<SafetyLicense> findByValidToBetween(LocalDate startDate, LocalDate endDate);

    /**
     * 根据主键ID删除安全许可证（逻辑删除）
     *
     * @param safetyLicenseId 安全许可证主键ID
     */
    void deleteById(Long safetyLicenseId);
}
