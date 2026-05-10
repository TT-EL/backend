package com.tongyin.application.personnel.service.impl;

import com.tongyin.application.personnel.dto.CreatePersonnelRequest;
import com.tongyin.application.personnel.dto.PersonnelResponse;
import com.tongyin.application.personnel.dto.UpdatePersonnelRequest;
import com.tongyin.application.personnel.assembler.PersonnelAssembler;
import com.tongyin.application.personnel.service.PersonnelApplicationService;
import com.tongyin.domain.personnel.model.Personnel;
import com.tongyin.domain.personnel.service.PersonnelDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
    private final PersonnelAssembler personnelAssembler;

    public PersonnelApplicationServiceImpl(PersonnelDomainService personnelDomainService, PersonnelAssembler personnelAssembler) {
        this.personnelDomainService = personnelDomainService;
        this.personnelAssembler = personnelAssembler;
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
        return personnelAssembler.toResponse(personnel);
    }

    @Override
    public PersonnelResponse getPersonnelById(Long personnelId) {
        Personnel personnel = personnelDomainService.getPersonnelById(personnelId);
        return personnelAssembler.toResponse(personnel);
    }

    @Override
    public PersonnelResponse getPersonnelByGlobalUserId(String globalUserId) {
        Personnel personnel = personnelDomainService.getPersonnelByGlobalUserId(globalUserId);
        return personnelAssembler.toResponse(personnel);
    }

    @Override
    public PersonnelResponse getPersonnelByBusinessKey(String businessKey) {
        Personnel personnel = personnelDomainService.getPersonnelByBusinessKey(businessKey);
        return personnelAssembler.toResponse(personnel);
    }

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
        return personnelAssembler.toResponse(personnel);
    }

    @Override
    public PersonnelResponse changePersonnelStatus(Long personnelId, String status, String operator) {
        Personnel personnel = personnelDomainService.changePersonnelStatus(personnelId, status, operator);
        return personnelAssembler.toResponse(personnel);
    }

    @Override
    public void resignPersonnel(Long personnelId, String operator) {
        personnelDomainService.resignPersonnel(personnelId, operator);
    }

    @Override
    public void activatePersonnel(Long personnelId, String operator) {
        personnelDomainService.activatePersonnel(personnelId, operator);
    }

    @Override
    public PersonnelResponse transferPersonnel(Long personnelId, Long newCompanyId, String operator) {
        Personnel personnel = personnelDomainService.transferPersonnel(personnelId, newCompanyId, operator);
        return personnelAssembler.toResponse(personnel);
    }

    @Override
    public void deletePersonnel(Long personnelId, String operator) {
        personnelDomainService.deletePersonnel(personnelId);
    }

    @Override
    public List<PersonnelResponse> listAllPersonnel() {
        List<Personnel> personnelList = personnelDomainService.listAllPersonnel();
        return personnelAssembler.toResponseList(personnelList);
    }

    @Override
    public List<PersonnelResponse> listPersonnelByCompanyId(Long companyId) {
        List<Personnel> personnelList = personnelDomainService.listPersonnelByCompanyId(companyId);
        return personnelAssembler.toResponseList(personnelList);
    }

    @Override
    public List<PersonnelResponse> listPersonnelByStatus(String status) {
        List<Personnel> personnelList = personnelDomainService.listPersonnelByStatus(status);
        return personnelAssembler.toResponseList(personnelList);
    }

    @Override
    public List<PersonnelResponse> listPersonnelByCompanyIdAndStatus(Long companyId, String status) {
        List<Personnel> personnelList = personnelDomainService.listPersonnelByCompanyIdAndStatus(companyId, status);
        return personnelAssembler.toResponseList(personnelList);
    }

    @Override
    public List<PersonnelResponse> searchPersonnel(String keyword) {
        List<Personnel> personnelList = personnelDomainService.searchPersonnel(keyword);
        return personnelAssembler.toResponseList(personnelList);
    }

    @Override
    public List<PersonnelResponse> listActivePersonnel() {
        List<Personnel> personnelList = personnelDomainService.listActivePersonnel();
        return personnelAssembler.toResponseList(personnelList);
    }
}
