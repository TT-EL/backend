package com.tongyin.infrastructure.persistence.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StatsMapper {

    @Select("SELECT COUNT(*) FROM ty_company_t WHERE delete_flag = 'N'")
    Long countCompanies();

    @Select("SELECT COUNT(*) FROM ty_personnel_t WHERE delete_flag = 'N'")
    Long countPersonnel();

    @Select("SELECT COUNT(*) FROM ty_certificate_t WHERE delete_flag = 'N'")
    Long countCertificates();

    @Select("SELECT COUNT(*) FROM ty_certificate_t WHERE delete_flag = 'N' AND expire_date BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '30 days'")
    Long countExpiringCertificates();

    @Select("SELECT COUNT(*) FROM ty_qualification_t WHERE delete_flag = 'N'")
    Long countQualifications();

    @Select("SELECT COUNT(*) FROM ty_qualification_t WHERE delete_flag = 'N' AND valid_to BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '30 days'")
    Long countExpiringQualifications();

    @Select("SELECT COUNT(*) FROM ty_safety_license_t WHERE delete_flag = 'N'")
    Long countSafetyLicenses();

    @Select("SELECT COUNT(*) FROM ty_safety_license_t WHERE delete_flag = 'N' AND valid_to BETWEEN CURRENT_DATE AND CURRENT_DATE + INTERVAL '30 days'")
    Long countExpiringSafetyLicenses();
}