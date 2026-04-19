package com.tongyin.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tongyin.domain.qualification.model.Qualification;
import com.tongyin.domain.qualification.repository.QualificationRepository;
import com.tongyin.infrastructure.persistence.converter.QualificationConverter;
import com.tongyin.infrastructure.persistence.mapper.QualificationMapper;
import com.tongyin.infrastructure.persistence.po.QualificationPO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 资质仓储实现类，基于MyBatis-Plus实现资质仓储接口的持久化契约。
 * <p>
 * 作为DDD仓储模式在基础设施层的具体实现，负责将领域模型的CRUD操作
 * 转换为对数据库的访问，通过 QualificationConverter 完成领域模型与PO的转换。
 * </p>
 */
@Repository
public class QualificationRepositoryImpl implements QualificationRepository {

    private final QualificationMapper qualificationMapper;
    private final QualificationConverter qualificationConverter;

    /**
     * 构造函数，注入资质Mapper和转换器。
     *
     * @param qualificationMapper    资质MyBatis-Plus Mapper
     * @param qualificationConverter 资质对象转换器
     */
    public QualificationRepositoryImpl(QualificationMapper qualificationMapper, 
                                        QualificationConverter qualificationConverter) {
        this.qualificationMapper = qualificationMapper;
        this.qualificationConverter = qualificationConverter;
    }

    /**
     * {@inheritDoc}
     * <p>根据主键是否为null判断执行新增或更新操作。</p>
     */
    @Override
    public Qualification save(Qualification qualification) {
        QualificationPO po = qualificationConverter.toPO(qualification);
        if (po.getQualificationId() == null) {
            qualificationMapper.insert(po);
        } else {
            qualificationMapper.updateById(po);
        }
        return qualificationConverter.toDomain(po);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Qualification> findById(Long qualificationId) {
        QualificationPO po = qualificationMapper.selectById(qualificationId);
        return Optional.ofNullable(po).map(qualificationConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Qualification> findByCertNo(String certNo) {
        LambdaQueryWrapper<QualificationPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationPO::getCertNo, certNo);
        QualificationPO po = qualificationMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(qualificationConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByCertNo(String certNo) {
        LambdaQueryWrapper<QualificationPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationPO::getCertNo, certNo);
        return qualificationMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Qualification> findAll() {
        List<QualificationPO> pos = qualificationMapper.selectList(null);
        return pos.stream().map(qualificationConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Qualification> findByCompanyId(Long companyId) {
        LambdaQueryWrapper<QualificationPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationPO::getCompanyId, companyId);
        List<QualificationPO> pos = qualificationMapper.selectList(wrapper);
        return pos.stream().map(qualificationConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Qualification> findByCertStatus(String certStatus) {
        LambdaQueryWrapper<QualificationPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationPO::getCertStatus, certStatus);
        List<QualificationPO> pos = qualificationMapper.selectList(wrapper);
        return pos.stream().map(qualificationConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Qualification> findByCompanyIdAndCertStatus(Long companyId, String certStatus) {
        LambdaQueryWrapper<QualificationPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualificationPO::getCompanyId, companyId)
               .eq(QualificationPO::getCertStatus, certStatus);
        List<QualificationPO> pos = qualificationMapper.selectList(wrapper);
        return pos.stream().map(qualificationConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteById(Long qualificationId) {
        qualificationMapper.deleteById(qualificationId);
    }
}
