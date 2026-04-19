package com.tongyin.domain.company.repository;

import com.tongyin.domain.company.model.Company;

import java.util.List;
import java.util.Optional;

/**
 * 公司仓储接口，定义公司聚合根的持久化契约。
 * <p>
 * 遵循DDD仓储模式，提供公司聚合根的增删改查能力，
 * 隔离领域层与基础设施层的持久化细节。
 * </p>
 */
public interface CompanyRepository {
    /**
     * 保存公司聚合根，新增或更新。
     *
     * @param company 公司领域模型
     * @return 保存后的公司领域模型，包含生成的主键
     */
    Company save(Company company);

    /**
     * 根据公司技术主键查询。
     *
     * @param companyId 公司技术主键
     * @return 公司领域模型，不存在则返回空的Optional
     */
    Optional<Company> findById(Long companyId);

    /**
     * 根据公司编码查询。
     *
     * @param companyCode 公司编码，唯一业务主键
     * @return 公司领域模型，不存在则返回空的Optional
     */
    Optional<Company> findByCompanyCode(String companyCode);

    /**
     * 根据统一社会信用代码查询。
     *
     * @param unifiedCreditCode 统一社会信用代码
     * @return 公司领域模型，不存在则返回空的Optional
     */
    Optional<Company> findByUnifiedCreditCode(String unifiedCreditCode);

    /**
     * 判断指定公司编码是否已存在。
     *
     * @param companyCode 公司编码
     * @return 存在返回true，否则返回false
     */
    boolean existsByCompanyCode(String companyCode);

    /**
     * 判断指定统一社会信用代码是否已存在。
     *
     * @param unifiedCreditCode 统一社会信用代码
     * @return 存在返回true，否则返回false
     */
    boolean existsByUnifiedCreditCode(String unifiedCreditCode);

    /**
     * 查询所有公司。
     *
     * @return 公司领域模型列表
     */
    List<Company> findAll();

    /**
     * 根据省市查询公司列表。
     *
     * @param province 省
     * @param city     市
     * @return 符合条件的公司领域模型列表
     */
    List<Company> findByProvinceAndCity(String province, String city);

    /**
     * 根据生效标识查询公司列表。
     *
     * @param effectiveFlag 生效标识，Y-生效，N-未生效
     * @return 符合条件的公司领域模型列表
     */
    List<Company> findByEffectiveFlag(String effectiveFlag);

    /**
     * 根据公司技术主键删除。
     *
     * @param companyId 公司技术主键
     */
    void deleteById(Long companyId);
}
