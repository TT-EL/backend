package com.tongyin.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tongyin.domain.safetylicense.model.SafetyLicense;
import com.tongyin.domain.safetylicense.repository.SafetyLicenseRepository;
import com.tongyin.infrastructure.persistence.converter.SafetyLicenseConverter;
import com.tongyin.infrastructure.persistence.mapper.SafetyLicenseMapper;
import com.tongyin.infrastructure.persistence.po.SafetyLicensePO;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 安全许可证仓储实现类
 * <p>
 * 基于MyBatis-Plus实现领域层定义的 SafetyLicenseRepository 接口。
 * 属于基础设施层（Infrastructure Layer），负责领域模型的持久化操作。
 * 通过SafetyLicenseConverter完成PO与领域对象的转换，通过SafetyLicenseMapper执行数据库操作。
 * </p>
 *
 * @author tongyin
 */
@Repository
public class SafetyLicenseRepositoryImpl implements SafetyLicenseRepository {

    /**
     * MyBatis-Plus Mapper，用于执行数据库操作
     */
    private final SafetyLicenseMapper safetyLicenseMapper;

    /**
     * 对象转换器，用于领域对象与持久化对象之间的转换
     */
    private final SafetyLicenseConverter safetyLicenseConverter;

    /**
     * 构造函数，注入Mapper和转换器
     *
     * @param safetyLicenseMapper    安全许可证Mapper实例
     * @param safetyLicenseConverter 安全许可证转换器实例
     */
    public SafetyLicenseRepositoryImpl(SafetyLicenseMapper safetyLicenseMapper,
                                        SafetyLicenseConverter safetyLicenseConverter) {
        this.safetyLicenseMapper = safetyLicenseMapper;
        this.safetyLicenseConverter = safetyLicenseConverter;
    }

    /**
     * {@inheritDoc}
     * <p>
     * 根据主键是否为null判断执行新增或更新操作。
     * </p>
     */
    @Override
    public SafetyLicense save(SafetyLicense safetyLicense) {
        SafetyLicensePO po = safetyLicenseConverter.toPO(safetyLicense);
        if (po.getSafetyLicenseId() == null) {
            safetyLicenseMapper.insert(po);
        } else {
            safetyLicenseMapper.updateById(po);
        }
        return safetyLicenseConverter.toDomain(po);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<SafetyLicense> findById(Long safetyLicenseId) {
        SafetyLicensePO po = safetyLicenseMapper.selectById(safetyLicenseId);
        return Optional.ofNullable(po).map(safetyLicenseConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<SafetyLicense> findByLicenseNo(String licenseNo) {
        LambdaQueryWrapper<SafetyLicensePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SafetyLicensePO::getLicenseNo, licenseNo);
        SafetyLicensePO po = safetyLicenseMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(safetyLicenseConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByLicenseNo(String licenseNo) {
        LambdaQueryWrapper<SafetyLicensePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SafetyLicensePO::getLicenseNo, licenseNo);
        return safetyLicenseMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicense> findAll() {
        List<SafetyLicensePO> pos = safetyLicenseMapper.selectList(null);
        return pos.stream().map(safetyLicenseConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicense> findByCompanyId(Long companyId) {
        LambdaQueryWrapper<SafetyLicensePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SafetyLicensePO::getCompanyId, companyId);
        List<SafetyLicensePO> pos = safetyLicenseMapper.selectList(wrapper);
        return pos.stream().map(safetyLicenseConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicense> findByLicenseStatus(String licenseStatus) {
        LambdaQueryWrapper<SafetyLicensePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SafetyLicensePO::getLicenseStatus, licenseStatus);
        List<SafetyLicensePO> pos = safetyLicenseMapper.selectList(wrapper);
        return pos.stream().map(safetyLicenseConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicense> findByValidToBefore(LocalDate date) {
        LambdaQueryWrapper<SafetyLicensePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.lt(SafetyLicensePO::getValidTo, date);
        List<SafetyLicensePO> pos = safetyLicenseMapper.selectList(wrapper);
        return pos.stream().map(safetyLicenseConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<SafetyLicense> findByValidToBetween(LocalDate startDate, LocalDate endDate) {
        LambdaQueryWrapper<SafetyLicensePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.ge(SafetyLicensePO::getValidTo, startDate);
        wrapper.le(SafetyLicensePO::getValidTo, endDate);
        List<SafetyLicensePO> pos = safetyLicenseMapper.selectList(wrapper);
        return pos.stream().map(safetyLicenseConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * <p>
     * 实际执行逻辑删除，由MyBatis-Plus的@TableLogic注解控制。
     * </p>
     */
    @Override
    public void deleteById(Long safetyLicenseId) {
        safetyLicenseMapper.deleteById(safetyLicenseId);
    }
}
