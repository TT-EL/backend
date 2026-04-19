package com.tongyin.application.personnel.service.impl;

import com.tongyin.application.personnel.dto.CreatePersonnelRequest;
import com.tongyin.application.personnel.dto.PersonnelResponse;
import com.tongyin.application.personnel.dto.UpdatePersonnelRequest;
import com.tongyin.application.personnel.service.PersonnelApplicationService;
import com.tongyin.domain.personnel.model.Personnel;
import com.tongyin.domain.personnel.service.PersonnelDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 人员应用服务实现
 * <p>
 * 编排人员领域服务完成各业务用例，负责DTO与领域模型之间的转换，
 * 管理事务边界。所有公开方法均在事务中执行。
 * </p>
 *
 * <p>DDD角色：应用服务实现（Application Service Implementation）</p>
 */
@Service
@Transactional
public class PersonnelApplicationServiceImpl implements PersonnelApplicationService {

    private final PersonnelDomainService personnelDomainService;

    /**
     * 构造函数，注入人员领域服务
     *
     * @param personnelDomainService 人员领域服务
     */
    public PersonnelApplicationServiceImpl(PersonnelDomainService personnelDomainService) {
        this.personnelDomainService = personnelDomainService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse createPersonnel(CreatePersonnelRequest request, String operator) {
        Personnel personnel = personnelDomainService.createPersonnel(
                request.getCompanyId(),
                request.getRealName(),
                request.getIdCardNo(),
                request.getMobile(),
                request.getEntryDate(),
                request.getStatus(),
                operator
        );
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse getPersonnelById(Long personnelId) {
        Personnel personnel = personnelDomainService.getPersonnelById(personnelId);
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse getPersonnelByGlobalUserId(String globalUserId) {
        Personnel personnel = personnelDomainService.getPersonnelByGlobalUserId(globalUserId);
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse getPersonnelByBusinessKey(String businessKey) {
        Personnel personnel = personnelDomainService.getPersonnelByBusinessKey(businessKey);
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse updatePersonnel(Long personnelId, UpdatePersonnelRequest request, String operator) {
        Personnel personnel = personnelDomainService.updatePersonnelInfo(
                personnelId,
                request.getRealName(),
                request.getMobile(),
                request.getIdCardNo(),
                request.getEntryDate(),
                operator
        );
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse changePersonnelStatus(Long personnelId, String status, String operator) {
        Personnel personnel = personnelDomainService.changePersonnelStatus(personnelId, status, operator);
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void resignPersonnel(Long personnelId, String operator) {
        personnelDomainService.resignPersonnel(personnelId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void activatePersonnel(Long personnelId, String operator) {
        personnelDomainService.activatePersonnel(personnelId, operator);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PersonnelResponse transferPersonnel(Long personnelId, Long newCompanyId, String operator) {
        Personnel personnel = personnelDomainService.transferPersonnel(personnelId, newCompanyId, operator);
        return toResponse(personnel);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deletePersonnel(Long personnelId, String operator) {
        personnelDomainService.deletePersonnel(personnelId);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<PersonnelResponse> listAllPersonnel() {
        List<Personnel> personnelList = personnelDomainService.listAllPersonnel();
        return personnelList.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<PersonnelResponse> listPersonnelByCompanyId(Long companyId) {
        List<Personnel> personnelList = personnelDomainService.listPersonnelByCompanyId(companyId);
        return personnelList.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<PersonnelResponse> listPersonnelByStatus(String status) {
        List<Personnel> personnelList = personnelDomainService.listPersonnelByStatus(status);
        return personnelList.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<PersonnelResponse> listPersonnelByCompanyIdAndStatus(Long companyId, String status) {
        List<Personnel> personnelList = personnelDomainService.listPersonnelByCompanyIdAndStatus(companyId, status);
        return personnelList.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<PersonnelResponse> searchPersonnel(String keyword) {
        List<Personnel> personnelList = personnelDomainService.searchPersonnel(keyword);
        return personnelList.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<PersonnelResponse> listActivePersonnel() {
        List<Personnel> personnelList = personnelDomainService.listActivePersonnel();
        return personnelList.stream().map(this::toResponse).collect(Collectors.toList());
    }

    /**
     * 将人员领域模型转换为响应DTO
     *
     * @param personnel 人员聚合根
     * @return 人员响应DTO
     */
    private PersonnelResponse toResponse(Personnel personnel) {
        return PersonnelResponse.builder()
                .personnelId(personnel.getPersonnelId())
                .globalUserId(personnel.getGlobalUserId())
                .businessKey(personnel.getBusinessKey())
                .companyId(personnel.getCompanyId())
                .realName(personnel.getRealName())
                .idCardNo(personnel.getIdCardNo())
                .mobile(personnel.getMobile())
                .entryDate(personnel.getEntryDate())
                .status(personnel.getStatus())
                .createdBy(personnel.getCreatedBy())
                .createDateTime(personnel.getCreateDateTime())
                .lastUpdateBy(personnel.getLastUpdateBy())
                .lastUpdateDateTime(personnel.getLastUpdateDateTime())
                .description(personnel.getDescription())
                .build();
    }
}
