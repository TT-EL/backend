package com.tongyin.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tongyin.domain.personnel.model.Personnel;
import com.tongyin.domain.personnel.repository.PersonnelRepository;
import com.tongyin.infrastructure.persistence.converter.PersonnelConverter;
import com.tongyin.infrastructure.persistence.mapper.PersonnelMapper;
import com.tongyin.infrastructure.persistence.po.PersonnelPO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 人员仓储实现
 * <p>
 * 基于MyBatis-Plus实现人员仓储接口，完成领域模型与持久化对象之间的转换，
 * 并通过Mapper接口执行具体的数据库操作。
 * </p>
 *
 * <p>DDD角色：仓储实现（Repository Implementation），属于基础设施层</p>
 */
@Repository
public class PersonnelRepositoryImpl implements PersonnelRepository {

    private final PersonnelMapper personnelMapper;
    private final PersonnelConverter personnelConverter;

    /**
     * 构造函数，注入人员Mapper和转换器
     *
     * @param personnelMapper    人员MyBatis-Plus Mapper
     * @param personnelConverter 人员对象转换器
     */
    public PersonnelRepositoryImpl(PersonnelMapper personnelMapper, PersonnelConverter personnelConverter) {
        this.personnelMapper = personnelMapper;
        this.personnelConverter = personnelConverter;
    }

    /**
     * {@inheritDoc}
     * <p>
     * 根据技术主键是否为空判断执行新增或更新操作。
     * </p>
     */
    @Override
    public Personnel save(Personnel personnel) {
        PersonnelPO po = personnelConverter.toPO(personnel);
        if (po.getPersonnelId() == null) {
            personnelMapper.insert(po);
        } else {
            personnelMapper.updateById(po);
        }
        return personnelConverter.toDomain(po);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Personnel> findById(Long personnelId) {
        PersonnelPO po = personnelMapper.selectById(personnelId);
        return Optional.ofNullable(po).map(personnelConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Personnel> findByGlobalUserId(String globalUserId) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getGlobalUserId, globalUserId);
        PersonnelPO po = personnelMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(personnelConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Personnel> findByBusinessKey(String businessKey) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getBusinessKey, businessKey);
        PersonnelPO po = personnelMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(personnelConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByGlobalUserId(String globalUserId) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getGlobalUserId, globalUserId);
        return personnelMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByBusinessKey(String businessKey) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getBusinessKey, businessKey);
        return personnelMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Personnel> findAll() {
        List<PersonnelPO> pos = personnelMapper.selectList(null);
        return pos.stream().map(personnelConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Personnel> findByCompanyId(Long companyId) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getCompanyId, companyId);
        List<PersonnelPO> pos = personnelMapper.selectList(wrapper);
        return pos.stream().map(personnelConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Personnel> findByStatus(String status) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getStatus, status);
        List<PersonnelPO> pos = personnelMapper.selectList(wrapper);
        return pos.stream().map(personnelConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Personnel> findByCompanyIdAndStatus(Long companyId, String status) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(PersonnelPO::getCompanyId, companyId);
        wrapper.eq(PersonnelPO::getStatus, status);
        List<PersonnelPO> pos = personnelMapper.selectList(wrapper);
        return pos.stream().map(personnelConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Personnel> findByNameOrMobile(String keyword) {
        LambdaQueryWrapper<PersonnelPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(PersonnelPO::getRealName, keyword)
                .or()
                .like(PersonnelPO::getMobile, keyword);
        List<PersonnelPO> pos = personnelMapper.selectList(wrapper);
        return pos.stream().map(personnelConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteById(Long personnelId) {
        personnelMapper.deleteById(personnelId);
    }
}
