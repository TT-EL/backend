package com.tongyin.application.safetylicense.service;

import com.tongyin.application.safetylicense.dto.CreateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.dto.SafetyLicenseResponse;
import com.tongyin.application.safetylicense.dto.UpdateSafetyLicenseRequest;

import java.util.List;

/**
 * 安全许可证应用服务接口
 * <p>
 * 定义安全许可证模块对外暴露的业务用例，属于应用层（Application Layer）。
 * 负责协调领域服务完成业务操作，并进行DTO与领域对象之间的转换。
 * 不包含业务规则，仅负责事务编排和权限校验等横切关注点。
 * </p>
 *
 * @author tongyin
 */
public interface SafetyLicenseApplicationService {

    /**
     * 创建安全许可证
     *
     * @param request  创建许可证请求DTO
     * @param operator 操作人标识
     * @return 创建成功的许可证响应DTO
     */
    SafetyLicenseResponse createSafetyLicense(CreateSafetyLicenseRequest request, String operator);

    /**
     * 根据主键ID查询安全许可证
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @return 许可证响应DTO
     */
    SafetyLicenseResponse getSafetyLicenseById(Long safetyLicenseId);

    /**
     * 根据许可证编号查询安全许可证
     *
     * @param licenseNo 许可证编号
     * @return 许可证响应DTO
     */
    SafetyLicenseResponse getSafetyLicenseByLicenseNo(String licenseNo);

    /**
     * 更新安全许可证基本信息
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param request         更新许可证请求DTO
     * @param operator        操作人标识
     * @return 更新后的许可证响应DTO
     */
    SafetyLicenseResponse updateSafetyLicense(Long safetyLicenseId, UpdateSafetyLicenseRequest request, String operator);

    /**
     * 更新许可证状态
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param status          目标状态值
     * @param operator        操作人标识
     * @return 更新后的许可证响应DTO
     */
    SafetyLicenseResponse updateLicenseStatus(Long safetyLicenseId, String status, String operator);

    /**
     * 将许可证标记为"已过期"
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param operator        操作人标识
     */
    void markAsExpired(Long safetyLicenseId, String operator);

    /**
     * 将许可证标记为"被吊销"
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param operator        操作人标识
     */
    void markAsRevoked(Long safetyLicenseId, String operator);

    /**
     * 将许可证标记为"延期中"
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param operator        操作人标识
     */
    void markAsExtending(Long safetyLicenseId, String operator);

    /**
     * 将许可证标记为"正常"
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param operator        操作人标识
     */
    void markAsNormal(Long safetyLicenseId, String operator);

    /**
     * 删除安全许可证（逻辑删除）
     *
     * @param safetyLicenseId 安全许可证主键ID
     * @param operator        操作人标识
     */
    void deleteSafetyLicense(Long safetyLicenseId, String operator);

    /**
     * 查询所有安全许可证
     *
     * @return 许可证响应DTO列表
     */
    List<SafetyLicenseResponse> listAllSafetyLicenses();

    /**
     * 根据公司ID查询该企业下的安全许可证
     *
     * @param companyId 公司ID
     * @return 许可证响应DTO列表
     */
    List<SafetyLicenseResponse> listSafetyLicensesByCompanyId(Long companyId);

    /**
     * 根据状态查询安全许可证
     *
     * @param status 许可证状态
     * @return 许可证响应DTO列表
     */
    List<SafetyLicenseResponse> listSafetyLicensesByStatus(String status);

    /**
     * 查询所有已过期的安全许可证
     *
     * @return 已过期的许可证响应DTO列表
     */
    List<SafetyLicenseResponse> listExpiredSafetyLicenses();

    /**
     * 查询指定天数内即将到期的安全许可证
     *
     * @param days 预警天数阈值
     * @return 即将到期的许可证响应DTO列表
     */
    List<SafetyLicenseResponse> listExpiringSoonSafetyLicenses(int days);

    /**
     * 批量检查并标记过期的许可证
     * <p>
     * 通常由定时任务调用，自动将已过期但仍处于正常状态的许可证标记为"已过期"。
     * </p>
     */
    void checkAndMarkExpiredLicenses();
}
