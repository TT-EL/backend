package com.tongyin.application.qualification.service;

import com.tongyin.application.qualification.dto.CreateQualificationRequest;
import com.tongyin.application.qualification.dto.QualificationResponse;
import com.tongyin.application.qualification.dto.UpdateQualificationRequest;

import java.util.List;

/**
 * 资质应用服务接口，定义资质管理的业务用例。
 * <p>
 * 作为应用层的门面，负责对外暴露资质的创建、查询、更新、删除及状态管理等业务能力，
 * 由应用服务实现类进行跨领域服务的编排和DTO转换。
 * </p>
 */
public interface QualificationApplicationService {

    /**
     * 创建新的资质证书。
     *
     * @param request  创建资质请求参数
     * @param operator 操作人
     * @return 创建成功的资质响应
     */
    QualificationResponse createQualification(CreateQualificationRequest request, String operator);

    /**
     * 根据资质ID查询资质详情。
     *
     * @param qualificationId 资质主键ID
     * @return 资质响应
     */
    QualificationResponse getQualificationById(Long qualificationId);

    /**
     * 根据证书编号查询资质详情。
     *
     * @param certNo 证书编号
     * @return 资质响应
     */
    QualificationResponse getQualificationByCertNo(String certNo);

    /**
     * 更新资质证书信息。
     *
     * @param qualificationId 资质主键ID
     * @param request         更新资质请求参数
     * @param operator        操作人
     * @return 更新后的资质响应
     */
    QualificationResponse updateQualification(Long qualificationId, UpdateQualificationRequest request, String operator);

    /**
     * 更新资质证书状态。
     *
     * @param qualificationId 资质主键ID
     * @param certStatus      目标证书状态
     * @param operator        操作人
     * @return 更新后的资质响应
     */
    QualificationResponse updateCertStatus(Long qualificationId, String certStatus, String operator);

    /**
     * 将指定资质标记为"已逾期"。
     *
     * @param qualificationId 资质主键ID
     * @param operator        操作人
     */
    void markAsExpired(Long qualificationId, String operator);

    /**
     * 将指定资质标记为"注销"。
     *
     * @param qualificationId 资质主键ID
     * @param operator        操作人
     */
    void markAsCancelled(Long qualificationId, String operator);

    /**
     * 启动资质变更流程。
     *
     * @param qualificationId 资质主键ID
     * @param operator        操作人
     */
    void startChange(Long qualificationId, String operator);

    /**
     * 完成资质变更流程。
     *
     * @param qualificationId 资质主键ID
     * @param operator        操作人
     */
    void completeChange(Long qualificationId, String operator);

    /**
     * 逻辑删除指定资质。
     *
     * @param qualificationId 资质主键ID
     * @param operator        操作人
     */
    void deleteQualification(Long qualificationId, String operator);

    /**
     * 查询所有资质。
     *
     * @return 资质响应列表
     */
    List<QualificationResponse> listAllQualifications();

    /**
     * 根据公司ID查询其下所有资质。
     *
     * @param companyId 公司ID
     * @return 资质响应列表
     */
    List<QualificationResponse> listQualificationsByCompanyId(Long companyId);

    /**
     * 根据证书状态查询资质。
     *
     * @param certStatus 证书状态
     * @return 资质响应列表
     */
    List<QualificationResponse> listQualificationsByStatus(String certStatus);

    /**
     * 根据公司ID和证书状态联合查询资质。
     *
     * @param companyId  公司ID
     * @param certStatus 证书状态
     * @return 资质响应列表
     */
    List<QualificationResponse> listQualificationsByCompanyIdAndStatus(Long companyId, String certStatus);
}
