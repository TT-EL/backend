package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.personnel.dto.CreatePersonnelRequest;
import com.tongyin.application.personnel.dto.PersonnelResponse;
import com.tongyin.application.personnel.dto.UpdatePersonnelRequest;
import com.tongyin.application.personnel.service.PersonnelApplicationService;
import com.tongyin.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personnel")
@Tag(name = "人员管理", description = "人员信息管理接口")
public class PersonnelController {

    private final PersonnelApplicationService personnelApplicationService;

    public PersonnelController(PersonnelApplicationService personnelApplicationService) {
        this.personnelApplicationService = personnelApplicationService;
    }

    @PostMapping
    @Operation(summary = "创建人员", description = "创建新的人员信息")
    public ResponseEntity<Result<PersonnelResponse>> createPersonnel(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreatePersonnelRequest request) {
        String operator = userDetails.getUsername();
        PersonnelResponse response = personnelApplicationService.createPersonnel(request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{personnelId}")
    @Operation(summary = "获取人员信息", description = "根据人员ID获取人员详细信息")
    public ResponseEntity<Result<PersonnelResponse>> getPersonnelById(
            @Parameter(description = "人员ID") @PathVariable Long personnelId) {
        PersonnelResponse response = personnelApplicationService.getPersonnelById(personnelId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/global/{globalUserId}")
    @Operation(summary = "根据全局用户ID获取人员信息", description = "根据全局用户ID获取人员详细信息")
    public ResponseEntity<Result<PersonnelResponse>> getPersonnelByGlobalUserId(
            @Parameter(description = "全局用户ID") @PathVariable String globalUserId) {
        PersonnelResponse response = personnelApplicationService.getPersonnelByGlobalUserId(globalUserId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/key/{businessKey}")
    @Operation(summary = "根据业务主键获取人员信息", description = "根据业务主键获取人员详细信息")
    public ResponseEntity<Result<PersonnelResponse>> getPersonnelByBusinessKey(
            @Parameter(description = "业务主键") @PathVariable String businessKey) {
        PersonnelResponse response = personnelApplicationService.getPersonnelByBusinessKey(businessKey);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{personnelId}")
    @Operation(summary = "更新人员信息", description = "更新人员的基本信息")
    public ResponseEntity<Result<PersonnelResponse>> updatePersonnel(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "人员ID") @PathVariable Long personnelId,
            @Valid @RequestBody UpdatePersonnelRequest request) {
        String operator = userDetails.getUsername();
        PersonnelResponse response = personnelApplicationService.updatePersonnel(personnelId, request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{personnelId}/status")
    @Operation(summary = "更改人员状态", description = "更改人员状态（在职、离职、兼职、挂证）")
    public ResponseEntity<Result<PersonnelResponse>> changePersonnelStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "人员ID") @PathVariable Long personnelId,
            @Parameter(description = "新状态") @RequestParam String status) {
        String operator = userDetails.getUsername();
        PersonnelResponse response = personnelApplicationService.changePersonnelStatus(personnelId, status, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{personnelId}/resign")
    @Operation(summary = "人员离职", description = "将人员状态设置为离职")
    public ResponseEntity<Result<Void>> resignPersonnel(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "人员ID") @PathVariable Long personnelId) {
        String operator = userDetails.getUsername();
        personnelApplicationService.resignPersonnel(personnelId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{personnelId}/activate")
    @Operation(summary = "激活人员", description = "将人员状态设置为在职")
    public ResponseEntity<Result<Void>> activatePersonnel(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "人员ID") @PathVariable Long personnelId) {
        String operator = userDetails.getUsername();
        personnelApplicationService.activatePersonnel(personnelId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{personnelId}/transfer")
    @Operation(summary = "人员调动", description = "将人员调动到其他公司")
    public ResponseEntity<Result<PersonnelResponse>> transferPersonnel(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "人员ID") @PathVariable Long personnelId,
            @Parameter(description = "新公司ID") @RequestParam Long companyId) {
        String operator = userDetails.getUsername();
        PersonnelResponse response = personnelApplicationService.transferPersonnel(personnelId, companyId, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @DeleteMapping("/{personnelId}")
    @Operation(summary = "删除人员", description = "软删除指定人员")
    public ResponseEntity<Result<Void>> deletePersonnel(
            @AuthenticationPrincipal UserDetails userDetails,
            @Parameter(description = "人员ID") @PathVariable Long personnelId) {
        String operator = userDetails.getUsername();
        personnelApplicationService.deletePersonnel(personnelId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping
    @Operation(summary = "获取所有人员列表", description = "获取所有人员信息列表")
    public ResponseEntity<Result<List<PersonnelResponse>>> listAllPersonnel() {
        List<PersonnelResponse> responses = personnelApplicationService.listAllPersonnel();
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/company/{companyId}")
    @Operation(summary = "根据公司ID查询人员", description = "根据公司ID查询人员列表")
    public ResponseEntity<Result<List<PersonnelResponse>>> listPersonnelByCompanyId(
            @Parameter(description = "公司ID") @PathVariable Long companyId) {
        List<PersonnelResponse> responses = personnelApplicationService.listPersonnelByCompanyId(companyId);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态查询人员", description = "根据状态查询人员列表")
    public ResponseEntity<Result<List<PersonnelResponse>>> listPersonnelByStatus(
            @Parameter(description = "状态") @PathVariable String status) {
        List<PersonnelResponse> responses = personnelApplicationService.listPersonnelByStatus(status);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/company/{companyId}/status/{status}")
    @Operation(summary = "根据公司ID和状态查询人员", description = "根据公司ID和状态查询人员列表")
    public ResponseEntity<Result<List<PersonnelResponse>>> listPersonnelByCompanyIdAndStatus(
            @Parameter(description = "公司ID") @PathVariable Long companyId,
            @Parameter(description = "状态") @PathVariable String status) {
        List<PersonnelResponse> responses = personnelApplicationService.listPersonnelByCompanyIdAndStatus(companyId, status);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/search")
    @Operation(summary = "搜索人员", description = "根据姓名或手机号搜索人员")
    public ResponseEntity<Result<List<PersonnelResponse>>> searchPersonnel(
            @Parameter(description = "搜索关键词") @RequestParam String keyword) {
        List<PersonnelResponse> responses = personnelApplicationService.searchPersonnel(keyword);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/active")
    @Operation(summary = "获取所有在职人员", description = "获取所有在职状态的人员列表")
    public ResponseEntity<Result<List<PersonnelResponse>>> listActivePersonnel() {
        List<PersonnelResponse> responses = personnelApplicationService.listActivePersonnel();
        return ResponseEntity.ok(Result.success(responses));
    }
}
