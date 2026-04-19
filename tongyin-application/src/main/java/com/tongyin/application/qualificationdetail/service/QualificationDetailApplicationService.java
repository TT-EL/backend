package com.tongyin.application.qualificationdetail.service;

import com.tongyin.application.qualificationdetail.dto.CreateQualificationDetailRequest;
import com.tongyin.application.qualificationdetail.dto.QualificationDetailResponse;
import com.tongyin.application.qualificationdetail.dto.UpdateQualificationDetailRequest;

import java.util.List;

/**
 * 资质明细应用服务接口
 * <p>
 * 定义资质明细模块对外暴露的业务用例，属于DDD应用层。
 * 负责协调领域服务完成业务操作，并进行DTO与领域模型之间的转换。
 * </p>
 */
public interface QualificationDetailApplicationService {
    /**
     * 创建资质明细
     *
     * @param request  创建资质明细请求参数
     * @param operator 操作人
     * @return 创建成功的资质明细响应
     */
    QualificationDetailResponse create(CreateQualificationDetailRequest request, String operator);

    /**
     * 根据ID查询资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @return 资质明细响应
     */
    QualificationDetailResponse getById(Long qualificationDetailId);

    /**
     * 更新资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @param request               更新请求参数
     * @param operator              操作人
     * @return 更新后的资质明细响应
     */
    QualificationDetailResponse update(Long qualificationDetailId, UpdateQualificationDetailRequest request, String operator);

    /**
     * 将指定资质明细设为主项
     *
     * @param qualificationDetailId 资质明细ID
     * @param operator              操作人
     */
    void setAsPrimary(Long qualificationDetailId, String operator);

    /**
     * 逻辑删除指定资质明细
     *
     * @param qualificationDetailId 资质明细ID
     * @param operator              操作人
     */
    void delete(Long qualificationDetailId, String operator);

    /**
     * 根据资质证书ID查询其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 资质明细响应列表
     */
    List<QualificationDetailResponse> listByQualificationId(Long qualificationId);

    /**
     * 根据资质序列查询资质明细
     *
     * @param seqCode 资质序列编码（A/B/C）
     * @return 资质明细响应列表
     */
    List<QualificationDetailResponse> listBySeqCode(String seqCode);

    /**
     * 根据资质级别查询资质明细
     *
     * @param levelCode 资质级别编码（0/1/2/3）
     * @return 资质明细响应列表
     */
    List<QualificationDetailResponse> listByLevelCode(String levelCode);

    /**
     * 根据资质证书ID和资质序列联合查询资质明细
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @return 资质明细响应列表
     */
    List<QualificationDetailResponse> listByQualificationIdAndSeqCode(Long qualificationId, String seqCode);

    /**
     * 查询所有资质明细
     *
     * @return 所有资质明细响应列表
     */
    List<QualificationDetailResponse> listAll();
}
