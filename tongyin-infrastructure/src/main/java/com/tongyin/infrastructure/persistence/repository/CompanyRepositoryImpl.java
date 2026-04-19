package com.tongyin.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tongyin.domain.company.model.Company;
import com.tongyin.domain.company.repository.CompanyRepository;
import com.tongyin.infrastructure.persistence.converter.CompanyConverter;
import com.tongyin.infrastructure.persistence.mapper.CompanyMapper;
import com.tongyin.infrastructure.persistence.po.CompanyPO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 公司仓储MyBatis-Plus实现。
 * <p>
 * 实现领域层定义的CompanyRepository接口，通过MyBatis-Plus的CompanyMapper
 * 完成公司数据的持久化操作，并通过CompanyConverter实现领域模型与持久化对象的转换。
 * </p>
 */
@Repository
public class CompanyRepositoryImpl implements CompanyRepository {

    private final CompanyMapper companyMapper;
    private final CompanyConverter companyConverter;

    /**
     * 构造函数，注入公司映射器和转换器。
     *
     * @param companyMapper    公司MyBatis-Plus映射器
     * @param companyConverter 公司领域模型与持久化对象转换器
     */
    public CompanyRepositoryImpl(CompanyMapper companyMapper, CompanyConverter companyConverter) {
        this.companyMapper = companyMapper;
        this.companyConverter = companyConverter;
    }

    /**
     * {@inheritDoc}
     * <p>根据主键是否为空判断执行新增或更新操作。</p>
     */
    @Override
    public Company save(Company company) {
        CompanyPO po = companyConverter.toPO(company);
        if (po.getCompanyId() == null) {
            companyMapper.insert(po);
        } else {
            companyMapper.updateById(po);
        }
        return companyConverter.toDomain(po);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Company> findById(Long companyId) {
        CompanyPO po = companyMapper.selectById(companyId);
        return Optional.ofNullable(po).map(companyConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Company> findByCompanyCode(String companyCode) {
        LambdaQueryWrapper<CompanyPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CompanyPO::getCompanyCode, companyCode);
        CompanyPO po = companyMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(companyConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Company> findByUnifiedCreditCode(String unifiedCreditCode) {
        LambdaQueryWrapper<CompanyPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CompanyPO::getUnifiedCreditCode, unifiedCreditCode);
        CompanyPO po = companyMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(companyConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByCompanyCode(String companyCode) {
        LambdaQueryWrapper<CompanyPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CompanyPO::getCompanyCode, companyCode);
        return companyMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     * <p>如果统一信用代码为空则直接返回false，不执行查询。</p>
     */
    @Override
    public boolean existsByUnifiedCreditCode(String unifiedCreditCode) {
        if (unifiedCreditCode == null || unifiedCreditCode.isBlank()) {
            return false;
        }
        LambdaQueryWrapper<CompanyPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CompanyPO::getUnifiedCreditCode, unifiedCreditCode);
        return companyMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Company> findAll() {
        List<CompanyPO> pos = companyMapper.selectList(null);
        return pos.stream().map(companyConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * <p>支持按省、市单独或组合查询。</p>
     */
    @Override
    public List<Company> findByProvinceAndCity(String province, String city) {
        LambdaQueryWrapper<CompanyPO> wrapper = new LambdaQueryWrapper<>();
        if (province != null && !province.isBlank()) {
            wrapper.eq(CompanyPO::getProvince, province);
        }
        if (city != null && !city.isBlank()) {
            wrapper.eq(CompanyPO::getCity, city);
        }
        List<CompanyPO> pos = companyMapper.selectList(wrapper);
        return pos.stream().map(companyConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Company> findByEffectiveFlag(String effectiveFlag) {
        LambdaQueryWrapper<CompanyPO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CompanyPO::getEffectiveFlag, effectiveFlag);
        List<CompanyPO> pos = companyMapper.selectList(wrapper);
        return pos.stream().map(companyConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * <p>执行物理删除（由MyBatis-Plus逻辑删除插件拦截）。</p>
     */
    @Override
    public void deleteById(Long companyId) {
        companyMapper.deleteById(companyId);
    }
}
