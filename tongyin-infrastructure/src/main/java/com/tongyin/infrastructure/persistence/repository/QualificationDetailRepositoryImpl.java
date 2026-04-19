package com.tongyin.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tongyin.domain.qualificationdetail.model.QualificationDetail;
import com.tongyin.domain.qualificationdetail.repository.QualificationDetailRepository;
import com.tongyin.infrastructure.persistence.converter.QualificationDetailConverter;
import com.tongyin.infrastructure.persistence.mapper.QualificationDetailMapper;
import com.tongyin.infrastructure.persistence.po.QualificationDetailPO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 资质明细仓储实现类
 * <p>
 * 基于MyBatis-Plus实现领域层定义的资质明细仓储接口。
 * 属于DDD基础设施层，负责领域模型与数据库之间的持久化操作，
 * 通过Converter完成PO与领域模型的双向转换。
 * </p>
 */
@Repository
public class QualificationDetailRepositoryImpl implements QualificationDetailRepository {

    private final QualificationDetailMapper mapper;
    private final QualificationDetailConverter converter;

    /**
     * 构造函数，注入Mapper和转换器
     *
     * @param mapper    资质明细MyBatis-Plus Mapper
     * @param converter 资质明细对象转换器
     */
    public QualificationDetailRepositoryImpl(QualificationDetailMapper mapper, QualificationDetailConverter converter) {
        this.mapper = mapper;
        this.converter = converter;
    }

    /**
     * 保存资质明细
     * <p>
     * 根据主键是否为null判断执行新增或更新操作。
     * </p>
     *
     * @param detail 待保存的资质明细领域模型
     * @return 保存后的资质明细领域模型
     */
    @Override
    public QualificationDetail save(QualificationDetail detail) {
        QualificationDetailPO po = converter.toPO(detail);
        if (po.getQualificationDetailId() == null) {
            mapper.insert(po);
        } else {
            mapper.updateById(po);
        }
        return converter.toDomain(po);
    }

    /**
     * 根据资质明细ID查询
     *
     * @param qualificationDetailId 资质明细ID
     * @return 包含资质明细的Optional，未找到时返回空Optional
     */
    @Override
    public Optional<QualificationDetail> findById(Long qualificationDetailId) {
        QualificationDetailPO po = mapper.selectById(qualificationDetailId);
        return Optional.ofNullable(po).map(converter::toDomain);
    }

    /**
     * 根据资质证书ID查询其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 该资质证书下的所有资质明细列表
     */
    @Override
    public List<QualificationDetail> findByQualificationId(Long qualificationId) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getQualificationId, qualificationId);
        List<QualificationDetailPO> pos = mapper.selectList(wrapper);
        return pos.stream().map(converter::toDomain).collect(Collectors.toList());
    }

    /**
     * 根据资质序列查询资质明细
     *
     * @param seqCode 资质序列编码
     * @return 匹配的资质明细列表
     */
    @Override
    public List<QualificationDetail> findBySeqCode(String seqCode) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getSeqCode, seqCode);
        List<QualificationDetailPO> pos = mapper.selectList(wrapper);
        return pos.stream().map(converter::toDomain).collect(Collectors.toList());
    }

    /**
     * 根据资质级别查询资质明细
     *
     * @param levelCode 资质级别编码
     * @return 匹配的资质明细列表
     */
    @Override
    public List<QualificationDetail> findByLevelCode(String levelCode) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getLevelCode, levelCode);
        List<QualificationDetailPO> pos = mapper.selectList(wrapper);
        return pos.stream().map(converter::toDomain).collect(Collectors.toList());
    }

    /**
     * 根据资质证书ID和资质序列联合查询资质明细
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @return 匹配的资质明细列表
     */
    @Override
    public List<QualificationDetail> findByQualificationIdAndSeqCode(Long qualificationId, String seqCode) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getQualificationId, qualificationId)
               .eq(QualificationDetailPO::getSeqCode, seqCode);
        List<QualificationDetailPO> pos = mapper.selectList(wrapper);
        return pos.stream().map(converter::toDomain).collect(Collectors.toList());
    }

    /**
     * 查询指定资质证书下的主项资质明细
     *
     * @param qualificationId 资质证书ID
     * @return 包含主项资质明细的Optional，未找到时返回空Optional
     */
    @Override
    public Optional<QualificationDetail> findPrimaryByQualificationId(Long qualificationId) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getQualificationId, qualificationId)
               .eq(QualificationDetailPO::getIsPrimary, "Y");
        QualificationDetailPO po = mapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(converter::toDomain);
    }

    /**
     * 判断指定的资质明细是否已存在
     * <p>
     * 根据资质ID、序列和专业联合判断。当specCode为空时，
     * 查询条件为specCode为null或空字符串。
     * </p>
     *
     * @param qualificationId 资质证书ID
     * @param seqCode         资质序列编码
     * @param specCode        资质类别/专业
     * @return 存在则返回true，否则返回false
     */
    @Override
    public boolean existsByQualificationIdAndSeqCodeAndSpecCode(Long qualificationId, String seqCode, String specCode) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getQualificationId, qualificationId)
               .eq(QualificationDetailPO::getSeqCode, seqCode);
        if (specCode != null && !specCode.isBlank()) {
            wrapper.eq(QualificationDetailPO::getSpecCode, specCode);
        } else {
            wrapper.and(w -> w.isNull(QualificationDetailPO::getSpecCode)
                    .or().eq(QualificationDetailPO::getSpecCode, ""));
        }
        return mapper.exists(wrapper);
    }

    /**
     * 查询所有资质明细
     *
     * @return 所有资质明细列表
     */
    @Override
    public List<QualificationDetail> findAll() {
        List<QualificationDetailPO> pos = mapper.selectList(null);
        return pos.stream().map(converter::toDomain).collect(Collectors.toList());
    }

    /**
     * 根据资质明细ID执行逻辑删除
     *
     * @param qualificationDetailId 待删除的资质明细ID
     */
    @Override
    public void deleteById(Long qualificationDetailId) {
        mapper.deleteById(qualificationDetailId);
    }

    /**
     * 根据资质证书ID删除其下所有资质明细
     *
     * @param qualificationId 资质证书ID
     */
    @Override
    public void deleteByQualificationId(Long qualificationId) {
        LambdaQueryWrapper<QualificationDetailPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationDetailPO::getQualificationId, qualificationId);
        mapper.delete(wrapper);
    }
}
