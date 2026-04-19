package com.tongyin.domain.qualificationdetail.repository;

import com.tongyin.domain.qualificationdetail.model.QualificationDetail;

import java.util.List;
import java.util.Optional;

/**
 * 资质明细仓储接口
 * <p>
 * 定义资质明细聚合根的持久化契约，属于DDD领域层的仓储抽象。
 * 具体实现由基础设施层提供，实现领域模型与持久化技术的解耦。
 * </p>
 */
public interface QualificationDetailRepository {
    /**
     * 保存资质明细
     * <p>
     * 如果明细ID为null则执行新增，否则执行更新。
     * </p>
     *
     * @param detail 待保存的资质明细实体
     * @return 保存后的资质明细实体（含生成的主键）
     */
    QualificationDetail save(QualificationDetail detail);

    /**
     * 根据资质明细ID查询
     *
     * @param qualificationDetailId 资质明细ID
     * @return 包含资质明细的Optional，未找到时返回空Optional
     */
    Optional<QualificationDetail> findById(Long qualificationDetailId);

    /**
     * 根据资质证书ID查询其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 该资质证书下的所有资质明细列表
     */
    List<QualificationDetail> findByQualificationId(Long qualificationId);

    /**
     * 根据资质序列查询资质明细
     *
     * @param seqCode 资质序列编码（A/B/C）
     * @return 匹配的资质明细列表
     */
    List<QualificationDetail> findBySeqCode(String seqCode);

    /**
     * 根据资质级别查询资质明细
     *
     * @param levelCode 资质级别编码（0/1/2/3）
     * @return 匹配的资质明细列表
     */
    List<QualificationDetail> findByLevelCode(String levelCode);

    /**
     * 根据资质证书ID和资质序列联合查询资质明细
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @return 匹配的资质明细列表
     */
    List<QualificationDetail> findByQualificationIdAndSeqCode(Long qualificationId, String seqCode);

    /**
     * 查询指定资质证书下的主项资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 包含主项资质明细的Optional，未找到时返回空Optional
     */
    Optional<QualificationDetail> findPrimaryByQualificationId(Long qualificationId);

    /**
     * 判断指定的资质明细是否已存在（根据资质ID、序列和专业联合判断）
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @param specCode        资质类别/专业
     * @return 存在则返回true，否则返回false
     */
    boolean existsByQualificationIdAndSeqCodeAndSpecCode(Long qualificationId, String seqCode, String specCode);

    /**
     * 查询所有资质明细
     *
     * @return 所有资质明细列表
     */
    List<QualificationDetail> findAll();

    /**
     * 根据资质明细ID执行逻辑删除
     *
     * @param qualificationDetailId 待删除的资质明细ID
     */
    void deleteById(Long qualificationDetailId);

    /**
     * 根据资质证书ID删除其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     */
    void deleteByQualificationId(Long qualificationId);
}
