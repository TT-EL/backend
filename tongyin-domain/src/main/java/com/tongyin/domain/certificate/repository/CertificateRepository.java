package com.tongyin.domain.certificate.repository;

import com.tongyin.domain.certificate.model.Certificate;
import com.tongyin.domain.certificate.model.CertificateMetrics;

import java.util.List;
import java.util.Optional;

/**
 * 证书仓储接口。
 * <p>
 * 定义证书聚合根的持久化操作契约，是领域层与基础设施层之间的防腐层。
 * 基础设施层通过实现此接口，屏蔽底层数据库访问细节（如MyBatis-Plus），
 * 使领域层不依赖于任何具体的持久化技术。
 * </p>
 * <p>
 * DDD角色：仓储（Repository），属于证书限界上下文（Certificate Bounded Context）。
 * </p>
 */
public interface CertificateRepository {

    /**
     * 获取证书状态统计指标。
     *
     * @return 证书状态统计值对象
     */
    CertificateMetrics getMetrics();

    /**
     * 保存证书聚合根。
     * <p>
     * 若证书不存在则新增，若已存在则更新。
     * </p>
     *
     * @param certificate 待保存的证书聚合根
     * @return 保存后的证书聚合根，包含生成的主键等信息
     */
    Certificate save(Certificate certificate);

    /**
     * 根据技术主键查询证书。
     *
     * @param certificateId 证书技术主键
     * @return 证书聚合根的Optional包装，未找到时返回空的Optional
     */
    Optional<Certificate> findById(Long certificateId);

    /**
     * 根据证书唯一标识UUID查询证书。
     *
     * @param certId 证书唯一标识UUID
     * @return 证书聚合根的Optional包装，未找到时返回空的Optional
     */
    Optional<Certificate> findByCertId(String certId);

    /**
     * 判断指定certId的证书是否已存在。
     *
     * @param certId 证书唯一标识UUID
     * @return 存在返回true，不存在返回false
     */
    boolean existsByCertId(String certId);

    /**
     * 查询所有证书（排除已逻辑删除的记录）。
     *
     * @return 证书聚合根列表
     */
    List<Certificate> findAll();

    /**
     * 根据关联人员全局ID查询其持有的所有证书。
     *
     * @param globalUserId 人员全局ID
     * @return 该人员名下的证书聚合根列表
     */
    List<Certificate> findByGlobalUserId(String globalUserId);

    /**
     * 根据证书大类查询证书列表。
     *
     * @param certType 证书大类：注册类、职称类、岗位类、特种作业类
     * @return 符合条件的证书聚合根列表
     */
    List<Certificate> findByCertType(String certType);

    /**
     * 根据证书状态查询证书列表。
     *
     * @param status 证书状态：正常、延续中、注销、被扣证
     * @return 符合条件的证书聚合根列表
     */
    List<Certificate> findByStatus(String status);

    /**
     * 根据人员全局ID和证书大类联合查询证书列表。
     *
     * @param globalUserId 人员全局ID
     * @param certType     证书大类
     * @return 符合条件的证书聚合根列表
     */
    List<Certificate> findByGlobalUserIdAndCertType(String globalUserId, String certType);

    /**
     * 查询即将到期的证书列表。
     * <p>
     * 查询状态为"正常"且有效期在指定天数内的证书，用于到期预警提醒。
     * </p>
     *
     * @param days 距离到期日的天数阈值
     * @return 即将到期的证书聚合根列表
     */
    List<Certificate> findExpiringSoon(int days);

    /**
     * 根据技术主键删除证书（逻辑删除）。
     *
     * @param certificateId 证书技术主键
     */
    void deleteById(Long certificateId);
}
