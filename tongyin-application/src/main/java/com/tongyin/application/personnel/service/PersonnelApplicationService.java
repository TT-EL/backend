package com.tongyin.application.personnel.service;

import com.tongyin.application.personnel.dto.CreatePersonnelRequest;
import com.tongyin.application.personnel.dto.PersonnelResponse;
import com.tongyin.application.personnel.dto.UpdatePersonnelRequest;

import java.util.List;

/**
 * 人员应用服务接口
 * <p>
 * 定义人员模块面向用例的服务契约，是应用层的入口。
 * 负责编排领域服务完成业务用例，协调请求DTO与响应DTO之间的转换。
 * </p>
 *
 * <p>DDD角色：应用服务（Application Service）</p>
 */
public interface PersonnelApplicationService {
    /**
     * 创建人员
     *
     * @param request  创建人员请求DTO
     * @param operator 操作人
     * @return 创建成功后的人员响应DTO
     */
    PersonnelResponse createPersonnel(CreatePersonnelRequest request, String operator);

    /**
     * 根据技术主键查询人员
     *
     * @param personnelId 技术主键
     * @return 人员响应DTO
     */
    PersonnelResponse getPersonnelById(Long personnelId);

    /**
     * 根据全局唯一标识UUID查询人员
     *
     * @param globalUserId 全局唯一标识UUID
     * @return 人员响应DTO
     */
    PersonnelResponse getPersonnelByGlobalUserId(String globalUserId);

    /**
     * 根据业务主键查询人员
     *
     * @param businessKey 业务主键
     * @return 人员响应DTO
     */
    PersonnelResponse getPersonnelByBusinessKey(String businessKey);

    /**
     * 更新人员基本信息
     *
     * @param personnelId 技术主键
     * @param request     更新人员请求DTO
     * @param operator    操作人
     * @return 更新后的人员响应DTO
     */
    PersonnelResponse updatePersonnel(Long personnelId, UpdatePersonnelRequest request, String operator);

    /**
     * 变更人员在职状态
     *
     * @param personnelId 技术主键
     * @param status      新状态值
     * @param operator    操作人
     * @return 变更后的人员响应DTO
     */
    PersonnelResponse changePersonnelStatus(Long personnelId, String status, String operator);

    /**
     * 办理人员离职
     *
     * @param personnelId 技术主键
     * @param operator    操作人
     */
    void resignPersonnel(Long personnelId, String operator);

    /**
     * 激活人员，将状态设置为在职
     *
     * @param personnelId 技术主键
     * @param operator    操作人
     */
    void activatePersonnel(Long personnelId, String operator);

    /**
     * 将人员调动到指定公司
     *
     * @param personnelId  技术主键
     * @param newCompanyId 目标公司ID
     * @param operator     操作人
     * @return 调动后的人员响应DTO
     */
    PersonnelResponse transferPersonnel(Long personnelId, Long newCompanyId, String operator);

    /**
     * 逻辑删除人员
     *
     * @param personnelId 技术主键
     * @param operator    操作人
     */
    void deletePersonnel(Long personnelId, String operator);

    /**
     * 查询全部人员列表
     *
     * @return 人员响应DTO列表
     */
    List<PersonnelResponse> listAllPersonnel();

    /**
     * 根据公司ID查询该公司下的全部人员
     *
     * @param companyId 公司ID
     * @return 人员响应DTO列表
     */
    List<PersonnelResponse> listPersonnelByCompanyId(Long companyId);

    /**
     * 根据在职状态查询人员列表
     *
     * @param status 在职状态
     * @return 人员响应DTO列表
     */
    List<PersonnelResponse> listPersonnelByStatus(String status);

    /**
     * 根据公司ID和在职状态联合查询人员列表
     *
     * @param companyId 公司ID
     * @param status    在职状态
     * @return 人员响应DTO列表
     */
    List<PersonnelResponse> listPersonnelByCompanyIdAndStatus(Long companyId, String status);

    /**
     * 按姓名或手机号模糊搜索人员
     *
     * @param keyword 搜索关键词
     * @return 匹配的人员响应DTO列表
     */
    List<PersonnelResponse> searchPersonnel(String keyword);

    /**
     * 查询全部在职人员列表
     *
     * @return 在职人员响应DTO列表
     */
    List<PersonnelResponse> listActivePersonnel();
}
