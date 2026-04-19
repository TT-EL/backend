package com.tongyin.infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tongyin.domain.certificate.model.Certificate;
import com.tongyin.domain.certificate.model.CertificateMetrics;
import com.tongyin.domain.certificate.repository.CertificateRepository;
import com.tongyin.infrastructure.persistence.converter.CertificateConverter;
import com.tongyin.infrastructure.persistence.mapper.CertificateMapper;
import com.tongyin.infrastructure.persistence.po.CertificatePO;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 证书仓储实现类。
 * <p>
 * 基于MyBatis-Plus实现领域层定义的CertificateRepository接口，
 * 负责证书聚合根的持久化操作，包括增删改查及各类条件查询。
 * 通过CertificateConverter完成PO与领域模型之间的转换，
 * 通过CertificateMapper执行实际的数据库操作。
 * </p>
 * <p>
 * DDD角色：仓储实现（Repository Implementation），属于基础设施层，
 * 是领域层仓储接口的具体技术实现。
 * </p>
 */
@Repository
public class CertificateRepositoryImpl implements CertificateRepository {

    private final CertificateMapper certificateMapper;
    private final CertificateConverter certificateConverter;

    /**
     * 构造函数，注入证书Mapper和转换器。
     *
     * @param certificateMapper    证书MyBatis-Plus Mapper
     * @param certificateConverter 证书对象转换器
     */
    public CertificateRepositoryImpl(CertificateMapper certificateMapper, CertificateConverter certificateConverter) {
        this.certificateMapper = certificateMapper;
        this.certificateConverter = certificateConverter;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CertificateMetrics getMetrics() {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(30);
        
        Long normal = certificateMapper.countNormal(today);
        Long expiringSoon = certificateMapper.countExpiringSoon(today, threshold);
        Long expired = certificateMapper.countExpired(today);
        
        return CertificateMetrics.builder()
                .normal(normal != null ? normal : 0L)
                .expiringSoon(expiringSoon != null ? expiringSoon : 0L)
                .expired(expired != null ? expired : 0L)
                .build();
    }

    /**
     * {@inheritDoc}
     * <p>
     * 根据主键是否为null判断新增或更新操作。
     * </p>
     */
    @Override
    public Certificate save(Certificate certificate) {
        CertificatePO po = certificateConverter.toPO(certificate);
        if (po.getCertificateId() == null) {
            certificateMapper.insert(po);
        } else {
            certificateMapper.updateById(po);
        }
        return certificateConverter.toDomain(po);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Certificate> findById(Long certificateId) {
        CertificatePO po = certificateMapper.selectById(certificateId);
        return Optional.ofNullable(po).map(certificateConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Certificate> findByCertId(String certId) {
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CertificatePO::getCertId, certId);
        CertificatePO po = certificateMapper.selectOne(wrapper);
        return Optional.ofNullable(po).map(certificateConverter::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean existsByCertId(String certId) {
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CertificatePO::getCertId, certId);
        return certificateMapper.exists(wrapper);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Certificate> findAll() {
        List<CertificatePO> pos = certificateMapper.selectList(null);
        return pos.stream().map(certificateConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Certificate> findByGlobalUserId(String globalUserId) {
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CertificatePO::getGlobalUserId, globalUserId);
        List<CertificatePO> pos = certificateMapper.selectList(wrapper);
        return pos.stream().map(certificateConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Certificate> findByCertType(String certType) {
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CertificatePO::getCertType, certType);
        List<CertificatePO> pos = certificateMapper.selectList(wrapper);
        return pos.stream().map(certificateConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Certificate> findByStatus(String status) {
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CertificatePO::getStatus, status);
        List<CertificatePO> pos = certificateMapper.selectList(wrapper);
        return pos.stream().map(certificateConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Certificate> findByGlobalUserIdAndCertType(String globalUserId, String certType) {
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CertificatePO::getGlobalUserId, globalUserId)
               .eq(CertificatePO::getCertType, certType);
        List<CertificatePO> pos = certificateMapper.selectList(wrapper);
        return pos.stream().map(certificateConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * <p>
     * 查询条件：有效期不为空、有效期在今天到阈值日期之间、状态为"正常"。
     * </p>
     */
    @Override
    public List<Certificate> findExpiringSoon(int days) {
        LocalDate today = LocalDate.now();
        LocalDate threshold = today.plusDays(days);
        
        LambdaQueryWrapper<CertificatePO> wrapper = new LambdaQueryWrapper<>();
        wrapper.isNotNull(CertificatePO::getExpireDate)
               .ge(CertificatePO::getExpireDate, today)
               .le(CertificatePO::getExpireDate, threshold)
               .eq(CertificatePO::getStatus, "正常");
        
        List<CertificatePO> pos = certificateMapper.selectList(wrapper);
        return pos.stream().map(certificateConverter::toDomain).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     * <p>
     * 通过MyBatis-Plus的@TableLogic注解自动实现逻辑删除。
     * </p>
     */
    @Override
    public void deleteById(Long certificateId) {
        certificateMapper.deleteById(certificateId);
    }
}
