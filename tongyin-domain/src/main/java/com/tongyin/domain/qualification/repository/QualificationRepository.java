package com.tongyin.domain.qualification.repository;

import com.tongyin.domain.qualification.model.Qualification;

import java.util.List;
import java.util.Optional;

/**
 * 资质仓储接口，定义资质聚合根的持久化契约。
 * <p>
 * 遵循DDD仓储模式，隔离领域模型与基础设施层的数据访问细节。
 * 提供资质聚合根的增删改查及多维度查询能力。
 * </p>
 */
public interface QualificationRepository {

    /**
     * 保存资质聚合根。
     * 如果资质ID为 null 则执行新增，否则执行更新。
     *
     * @param qualification 待保存的资质聚合根
     * @return 保存后的资质聚合根（含生成的主键）
     */
    Qualification save(Qualification qualification);

    /**
     * 根据资质ID查询资质聚合根。
     *
     * @param qualificationId 资质主键ID
     * @return 包含资质聚合根的 Optional，未找到时为空
     */
    Optional<Qualification> findById(Long qualificationId);

    /**
     * 根据证书编号查询资质聚合根。
     *
     * @param certNo 证书编号
     * @return 包含资质聚合根的 Optional，未找到时为空
     */
    Optional<Qualification> findByCertNo(String certNo);

    /**
     * 判断指定证书编号是否已存在。
     *
     * @param certNo 证书编号
     * @return 存在时返回 true，否则返回 false
     */
    boolean existsByCertNo(String certNo);

    /**
     * 查询所有资质聚合根。
     *
     * @return 资质聚合根列表
     */
    List<Qualification> findAll();

    /**
     * 根据公司ID查询其下所有资质聚合根。
     *
     * @param companyId 公司ID
     * @return 该公司下的资质聚合根列表
     */
    List<Qualification> findByCompanyId(Long companyId);

    /**
     * 根据证书状态查询资质聚合根。
     *
     * @param certStatus 证书状态
     * @return 符合状态的资质聚合根列表
     */
    List<Qualification> findByCertStatus(String certStatus);

    /**
     * 根据公司ID和证书状态联合查询资质聚合根。
     *
     * @param companyId  公司ID
     * @param certStatus 证书状态
     * @return 符合条件的资质聚合根列表
     */
    List<Qualification> findByCompanyIdAndCertStatus(Long companyId, String certStatus);

    /**
     * 根据资质ID删除资质记录。
     *
     * @param qualificationId 资质主键ID
     */
    void deleteById(Long qualificationId);
}
