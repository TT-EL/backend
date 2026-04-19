package com.tongyin.domain.personnel.repository;

import com.tongyin.domain.personnel.model.Personnel;

import java.util.List;
import java.util.Optional;

/**
 * 人员仓储接口
 * <p>
 * 提供人员聚合根的持久化能力，是领域层与基础设施层之间的防腐层接口。
 * 基础设施层需提供具体实现，以完成人员数据的存储与查询。
 * </p>
 *
 * <p>DDD角色：仓储（Repository）</p>
 */
public interface PersonnelRepository {
    /**
     * 保存人员信息，新增或更新
     *
     * @param personnel 人员聚合根
     * @return 保存后的人员聚合根
     */
    Personnel save(Personnel personnel);

    /**
     * 根据技术主键查询人员
     *
     * @param personnelId 技术主键
     * @return 人员聚合根的Optional包装，未找到则返回空
     */
    Optional<Personnel> findById(Long personnelId);

    /**
     * 根据全局唯一标识UUID查询人员
     *
     * @param globalUserId 全局唯一标识UUID
     * @return 人员聚合根的Optional包装，未找到则返回空
     */
    Optional<Personnel> findByGlobalUserId(String globalUserId);

    /**
     * 根据业务主键查询人员
     *
     * @param businessKey 业务主键，如 li_si_01
     * @return 人员聚合根的Optional包装，未找到则返回空
     */
    Optional<Personnel> findByBusinessKey(String businessKey);

    /**
     * 判断指定全局唯一标识的人员是否已存在
     *
     * @param globalUserId 全局唯一标识UUID
     * @return 存在返回true，否则返回false
     */
    boolean existsByGlobalUserId(String globalUserId);

    /**
     * 判断指定业务主键的人员是否已存在
     *
     * @param businessKey 业务主键
     * @return 存在返回true，否则返回false
     */
    boolean existsByBusinessKey(String businessKey);

    /**
     * 查询全部人员列表
     *
     * @return 人员聚合根列表
     */
    List<Personnel> findAll();

    /**
     * 根据公司ID查询该公司下的全部人员
     *
     * @param companyId 公司ID
     * @return 该公司下的人员聚合根列表
     */
    List<Personnel> findByCompanyId(Long companyId);

    /**
     * 根据在职状态查询人员列表
     *
     * @param status 在职状态：在职、离职、兼职、挂证
     * @return 符合条件的人员聚合根列表
     */
    List<Personnel> findByStatus(String status);

    /**
     * 根据公司ID和在职状态联合查询人员列表
     *
     * @param companyId 公司ID
     * @param status    在职状态
     * @return 符合条件的人员聚合根列表
     */
    List<Personnel> findByCompanyIdAndStatus(Long companyId, String status);

    /**
     * 按姓名或手机号模糊搜索人员
     *
     * @param keyword 搜索关键词，匹配姓名或手机号
     * @return 匹配的人员聚合根列表
     */
    List<Personnel> findByNameOrMobile(String keyword);

    /**
     * 根据技术主键物理删除人员
     *
     * @param personnelId 技术主键
     */
    void deleteById(Long personnelId);
}
