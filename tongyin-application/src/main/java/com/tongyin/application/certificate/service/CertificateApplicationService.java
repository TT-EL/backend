package com.tongyin.application.certificate.service;

import com.tongyin.application.certificate.dto.CertificateMetricsResponse;
import com.tongyin.application.certificate.dto.CertificateResponse;
import com.tongyin.application.certificate.dto.CreateCertificateRequest;
import com.tongyin.application.certificate.dto.UpdateCertificateRequest;

import java.time.LocalDate;
import java.util.List;

/**
 * 证书应用服务接口。
 * <p>
 * 定义证书模块对外暴露的业务用例，是适配层（如REST Controller）与领域层之间的桥梁。
 * 负责协调领域服务完成业务操作，并将领域对象转换为应用层DTO返回给调用方。
 * </p>
 * <p>
 * DDD角色：应用服务（Application Service），属于证书限界上下文（Certificate Bounded Context）。
 * </p>
 */
public interface CertificateApplicationService {

    /**
     * 获取证书状态统计指标。
     *
     * @return 证书状态统计响应DTO
     */
    CertificateMetricsResponse getCertificateMetrics();

    /**
     * 创建新证书。
     *
     * @param request  创建证书请求DTO
     * @param operator 操作人
     * @return 创建成功的证书响应DTO
     */
    CertificateResponse createCertificate(CreateCertificateRequest request, String operator);

    /**
     * 根据技术主键查询证书。
     *
     * @param certificateId 证书技术主键
     * @return 证书响应DTO
     */
    CertificateResponse getCertificateById(Long certificateId);

    /**
     * 根据证书唯一标识UUID查询证书。
     *
     * @param certId 证书唯一标识UUID
     * @return 证书响应DTO
     */
    CertificateResponse getCertificateByCertId(String certId);

    /**
     * 更新证书基本信息。
     *
     * @param certificateId 证书技术主键
     * @param request       更新证书请求DTO
     * @param operator      操作人
     * @return 更新后的证书响应DTO
     */
    CertificateResponse updateCertificate(Long certificateId, UpdateCertificateRequest request, String operator);

    /**
     * 续期证书。
     *
     * @param certificateId 证书技术主键
     * @param newExpireDate 新的有效期截止日期
     * @param operator      操作人
     * @return 续期后的证书响应DTO
     */
    CertificateResponse renewCertificate(Long certificateId, LocalDate newExpireDate, String operator);

    /**
     * 开始证书续期流程。
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     * @return 状态变更后的证书响应DTO
     */
    CertificateResponse startRenewalProcess(Long certificateId, String operator);

    /**
     * 注销证书。
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     */
    void revokeCertificate(Long certificateId, String operator);

    /**
     * 标记证书为被扣证状态。
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     */
    void markCertificateAsConfiscated(Long certificateId, String operator);

    /**
     * 删除证书（逻辑删除）。
     *
     * @param certificateId 证书技术主键
     * @param operator      操作人
     */
    void deleteCertificate(Long certificateId, String operator);

    /**
     * 查询所有证书列表。
     *
     * @return 证书响应DTO列表
     */
    List<CertificateResponse> listAllCertificates();

    /**
     * 根据人员全局ID查询其持有的证书列表。
     *
     * @param globalUserId 人员全局ID
     * @return 该人员名下的证书响应DTO列表
     */
    List<CertificateResponse> listCertificatesByGlobalUserId(String globalUserId);

    /**
     * 根据证书大类查询证书列表。
     *
     * @param certType 证书大类
     * @return 符合条件的证书响应DTO列表
     */
    List<CertificateResponse> listCertificatesByCertType(String certType);

    /**
     * 根据证书状态查询证书列表。
     *
     * @param status 证书状态
     * @return 符合条件的证书响应DTO列表
     */
    List<CertificateResponse> listCertificatesByStatus(String status);

    /**
     * 根据人员全局ID和证书大类联合查询证书列表。
     *
     * @param globalUserId 人员全局ID
     * @param certType     证书大类
     * @return 符合条件的证书响应DTO列表
     */
    List<CertificateResponse> listCertificatesByUserAndType(String globalUserId, String certType);

    /**
     * 查询即将到期的证书列表，用于到期预警。
     *
     * @param days 距离到期日的天数阈值，为null或小于等于0时默认为30天
     * @return 即将到期的证书响应DTO列表
     */
    List<CertificateResponse> listExpiringSoonCertificates(Integer days);
}
