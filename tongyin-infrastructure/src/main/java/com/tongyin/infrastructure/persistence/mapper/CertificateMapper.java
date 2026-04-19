package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.CertificatePO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.time.LocalDate;

/**
 * 证书MyBatis-Plus Mapper接口。
 * <p>
 * 继承MyBatis-Plus的BaseMapper，提供证书PO的基础CRUD操作。
 * 通过泛型绑定CertificatePO，自动获得insert、deleteById、updateById、selectById等常用方法。
 * </p>
 * <p>
 * DDD角色：数据访问映射器，属于基础设施层持久化实现的一部分。
 * </p>
 */
@Mapper
public interface CertificateMapper extends BaseMapper<CertificatePO> {

    @Select("SELECT COUNT(*) FROM ty_certificate_t WHERE status = '正常' AND (expire_date IS NULL OR expire_date >= #{today}) AND delete_flag = 'N'")
    Long countNormal(@Param("today") LocalDate today);

    @Select("SELECT COUNT(*) FROM ty_certificate_t WHERE status = '正常' AND expire_date IS NOT NULL AND expire_date >= #{today} AND expire_date <= #{threshold} AND delete_flag = 'N'")
    Long countExpiringSoon(@Param("today") LocalDate today, @Param("threshold") LocalDate threshold);

    @Select("SELECT COUNT(*) FROM ty_certificate_t WHERE expire_date IS NOT NULL AND expire_date < #{today} AND delete_flag = 'N'")
    Long countExpired(@Param("today") LocalDate today);
}
