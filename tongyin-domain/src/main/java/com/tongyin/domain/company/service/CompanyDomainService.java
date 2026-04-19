package com.tongyin.domain.company.service;

import com.tongyin.domain.company.model.Company;
import com.tongyin.domain.company.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 公司领域服务，封装公司创建、状态管理和查询等核心业务规则。
 * <p>
 * 负责编排公司聚合根的创建流程（包括编码唯一性校验）、状态变更（激活/停用/删除）
 * 以及按多种条件查询公司列表。所有业务校验和规则在此层完成。
 * </p>
 */
@Service
public class CompanyDomainService {

    private final CompanyRepository companyRepository;

    /**
     * 构造函数，注入公司仓储。
     *
     * @param companyRepository 公司仓储接口
     */
    public CompanyDomainService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    /**
     * 创建公司，校验编码和统一信用代码的唯一性后持久化。
     *
     * @param companyCode       公司编码，唯一业务主键
     * @param companyName       公司全称
     * @param shortName         公司简称
     * @param unifiedCreditCode 统一社会信用代码
     * @param landlinePhone     座机电话
     * @param entityType        公司类型
     * @param industry          所属行业
     * @param employeeRange     人员规模区间
     * @param annualRevenue     营收规模区间
     * @param companyRank       公司级别
     * @param address           详细地址
     * @param province          省
     * @param city              市
     * @param district          区
     * @param createdBy         创建人
     * @return 创建成功后的公司领域模型
     * @throws IllegalArgumentException 如果公司编码已存在
     * @throws IllegalArgumentException 如果统一社会信用代码已存在
     */
    public Company createCompany(String companyCode, String companyName, String shortName,
                                  String unifiedCreditCode, String landlinePhone,
                                  String entityType, String industry, String employeeRange,
                                  String annualRevenue, String companyRank, String address,
                                  String province, String city, String district, String createdBy) {
        if (companyRepository.existsByCompanyCode(companyCode)) {
            throw new IllegalArgumentException("公司编码已存在");
        }
        if (unifiedCreditCode != null && !unifiedCreditCode.isBlank() 
            && companyRepository.existsByUnifiedCreditCode(unifiedCreditCode)) {
            throw new IllegalArgumentException("统一信用代码已存在");
        }

        Company company = Company.builder()
                .companyCode(companyCode)
                .companyName(companyName)
                .shortName(shortName)
                .unifiedCreditCode(unifiedCreditCode)
                .landlinePhone(landlinePhone)
                .entityType(entityType)
                .industry(industry)
                .employeeRange(employeeRange)
                .annualRevenue(annualRevenue)
                .companyRank(companyRank)
                .address(address)
                .province(province)
                .city(city)
                .district(district)
                .effectiveFlag("Y")
                .createdBy(createdBy)
                .createDateTime(LocalDateTime.now())
                .lastUpdateBy(createdBy)
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();

        return companyRepository.save(company);
    }

    /**
     * 根据公司技术主键查询公司。
     *
     * @param companyId 公司技术主键
     * @return 公司领域模型
     * @throws IllegalArgumentException 如果公司不存在
     */
    public Company getCompanyById(Long companyId) {
        return companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));
    }

    /**
     * 根据公司编码查询公司。
     *
     * @param companyCode 公司编码
     * @return 公司领域模型
     * @throws IllegalArgumentException 如果公司不存在
     */
    public Company getCompanyByCode(String companyCode) {
        return companyRepository.findByCompanyCode(companyCode)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));
    }

    /**
     * 更新公司基本信息，要求公司存在且处于生效状态。
     *
     * @param companyId     公司技术主键
     * @param companyName   公司全称
     * @param shortName     公司简称
     * @param landlinePhone 座机电话
     * @param entityType    公司类型
     * @param industry      所属行业
     * @param employeeRange 人员规模区间
     * @param annualRevenue 营收规模区间
     * @param companyRank   公司级别
     * @param lastUpdateBy  最后更新人
     * @return 更新后的公司领域模型
     * @throws IllegalArgumentException 如果公司不存在
     * @throws IllegalArgumentException 如果公司已失效或已删除
     */
    public Company updateCompanyBasicInfo(Long companyId, String companyName, String shortName,
                                           String landlinePhone, String entityType, String industry,
                                           String employeeRange, String annualRevenue, String companyRank,
                                           String lastUpdateBy) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));

        if (!company.isEffective()) {
            throw new IllegalArgumentException("公司已失效或删除");
        }

        company.updateBasicInfo(companyName, shortName, landlinePhone, entityType, 
                                industry, employeeRange, annualRevenue, companyRank);
        company.setLastUpdateBy(lastUpdateBy);
        return companyRepository.save(company);
    }

    /**
     * 更新公司地址信息，要求公司存在且处于生效状态。
     *
     * @param companyId    公司技术主键
     * @param address      详细地址
     * @param province     省
     * @param city         市
     * @param district     区
     * @param lastUpdateBy 最后更新人
     * @return 更新后的公司领域模型
     * @throws IllegalArgumentException 如果公司不存在
     * @throws IllegalArgumentException 如果公司已失效或已删除
     */
    public Company updateCompanyAddress(Long companyId, String address, String province,
                                         String city, String district, String lastUpdateBy) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));

        if (!company.isEffective()) {
            throw new IllegalArgumentException("公司已失效或删除");
        }

        company.updateAddress(address, province, city, district);
        company.setLastUpdateBy(lastUpdateBy);
        return companyRepository.save(company);
    }

    /**
     * 激活公司，将生效标识置为Y。
     *
     * @param companyId 公司技术主键
     * @throws IllegalArgumentException 如果公司不存在
     */
    public void activateCompany(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));
        company.activate();
        companyRepository.save(company);
    }

    /**
     * 停用公司，将生效标识置为N。
     *
     * @param companyId 公司技术主键
     * @throws IllegalArgumentException 如果公司不存在
     */
    public void deactivateCompany(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));
        company.deactivate();
        companyRepository.save(company);
    }

    /**
     * 软删除公司，将删除标识置为Y。
     *
     * @param companyId 公司技术主键
     * @throws IllegalArgumentException 如果公司不存在
     */
    public void deleteCompany(Long companyId) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new IllegalArgumentException("公司不存在"));
        company.markAsDeleted();
        companyRepository.save(company);
    }

    /**
     * 查询所有公司列表。
     *
     * @return 公司领域模型列表
     */
    public List<Company> listAllCompanies() {
        return companyRepository.findAll();
    }

    /**
     * 根据省市查询公司列表。
     *
     * @param province 省
     * @param city     市
     * @return 符合条件的公司领域模型列表
     */
    public List<Company> listCompaniesByLocation(String province, String city) {
        return companyRepository.findByProvinceAndCity(province, city);
    }

    /**
     * 查询所有生效状态的公司列表。
     *
     * @return 生效状态的公司领域模型列表
     */
    public List<Company> listEffectiveCompanies() {
        return companyRepository.findByEffectiveFlag("Y");
    }
}
