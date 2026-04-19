package com.tongyin.application.company.service;

import com.tongyin.application.company.dto.CompanyResponse;
import com.tongyin.application.company.dto.CreateCompanyRequest;
import com.tongyin.application.company.dto.UpdateCompanyRequest;

import java.util.List;

/**
 * 公司应用服务接口，定义公司管理的业务用例。
 * <p>
 * 作为应用层的入口，负责编排公司CRUD和状态管理等业务流程，
 * 实现领域模型与外部展示层之间的解耦。
 * </p>
 */
public interface CompanyApplicationService {
    /**
     * 创建公司。
     *
     * @param request  创建公司请求数据
     * @param operator 操作人
     * @return 创建成功的公司响应信息
     */
    CompanyResponse createCompany(CreateCompanyRequest request, String operator);

    /**
     * 根据公司技术主键查询公司信息。
     *
     * @param companyId 公司技术主键
     * @return 公司响应信息
     */
    CompanyResponse getCompanyById(Long companyId);

    /**
     * 根据公司编码查询公司信息。
     *
     * @param companyCode 公司编码
     * @return 公司响应信息
     */
    CompanyResponse getCompanyByCode(String companyCode);

    /**
     * 更新公司信息，包括基本信息和地址信息。
     *
     * @param companyId 公司技术主键
     * @param request   更新公司请求数据
     * @param operator  操作人
     * @return 更新后的公司响应信息
     */
    CompanyResponse updateCompany(Long companyId, UpdateCompanyRequest request, String operator);

    /**
     * 激活公司。
     *
     * @param companyId 公司技术主键
     * @param operator  操作人
     */
    void activateCompany(Long companyId, String operator);

    /**
     * 停用公司。
     *
     * @param companyId 公司技术主键
     * @param operator  操作人
     */
    void deactivateCompany(Long companyId, String operator);

    /**
     * 删除公司（软删除）。
     *
     * @param companyId 公司技术主键
     * @param operator  操作人
     */
    void deleteCompany(Long companyId, String operator);

    /**
     * 查询所有公司列表。
     *
     * @return 公司响应信息列表
     */
    List<CompanyResponse> listAllCompanies();

    /**
     * 根据省市查询公司列表。
     *
     * @param province 省
     * @param city     市
     * @return 符合条件的公司响应信息列表
     */
    List<CompanyResponse> listCompaniesByLocation(String province, String city);

    /**
     * 查询所有生效状态的公司列表。
     *
     * @return 生效状态的公司响应信息列表
     */
    List<CompanyResponse> listEffectiveCompanies();
}
