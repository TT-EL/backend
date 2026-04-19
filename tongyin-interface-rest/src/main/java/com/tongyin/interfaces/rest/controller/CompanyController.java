package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.company.dto.CompanyResponse;
import com.tongyin.application.company.dto.CreateCompanyRequest;
import com.tongyin.application.company.dto.UpdateCompanyRequest;
import com.tongyin.application.company.service.CompanyApplicationService;
import com.tongyin.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
@Tag(name = "公司管理", description = "公司信息管理接口")
public class CompanyController {

    private final CompanyApplicationService companyApplicationService;

    public CompanyController(CompanyApplicationService companyApplicationService) {
        this.companyApplicationService = companyApplicationService;
    }

    @PostMapping
    @Operation(summary = "创建公司", description = "创建新的公司信息")
    public ResponseEntity<Result<CompanyResponse>> createCompany(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateCompanyRequest request) {
        String operator = userDetails.getUsername();
        CompanyResponse response = companyApplicationService.createCompany(request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{companyId}")
    @Operation(summary = "获取公司信息", description = "根据公司ID获取公司详细信息")
    public ResponseEntity<Result<CompanyResponse>> getCompanyById(@PathVariable Long companyId) {
        CompanyResponse response = companyApplicationService.getCompanyById(companyId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/code/{companyCode}")
    @Operation(summary = "根据公司编码获取公司信息", description = "根据公司编码获取公司详细信息")
    public ResponseEntity<Result<CompanyResponse>> getCompanyByCode(@PathVariable String companyCode) {
        CompanyResponse response = companyApplicationService.getCompanyByCode(companyCode);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{companyId}")
    @Operation(summary = "更新公司信息", description = "更新公司的基本信息和地址信息")
    public ResponseEntity<Result<CompanyResponse>> updateCompany(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long companyId,
            @Valid @RequestBody UpdateCompanyRequest request) {
        String operator = userDetails.getUsername();
        CompanyResponse response = companyApplicationService.updateCompany(companyId, request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{companyId}/activate")
    @Operation(summary = "激活公司", description = "激活指定公司")
    public ResponseEntity<Result<Void>> activateCompany(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long companyId) {
        String operator = userDetails.getUsername();
        companyApplicationService.activateCompany(companyId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{companyId}/deactivate")
    @Operation(summary = "停用公司", description = "停用指定公司")
    public ResponseEntity<Result<Void>> deactivateCompany(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long companyId) {
        String operator = userDetails.getUsername();
        companyApplicationService.deactivateCompany(companyId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/{companyId}")
    @Operation(summary = "删除公司", description = "软删除指定公司")
    public ResponseEntity<Result<Void>> deleteCompany(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long companyId) {
        String operator = userDetails.getUsername();
        companyApplicationService.deleteCompany(companyId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping
    @Operation(summary = "获取所有公司列表", description = "获取所有公司信息列表")
    public ResponseEntity<Result<List<CompanyResponse>>> listAllCompanies() {
        List<CompanyResponse> responses = companyApplicationService.listAllCompanies();
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/location")
    @Operation(summary = "根据地区查询公司", description = "根据省市查询公司列表")
    public ResponseEntity<Result<List<CompanyResponse>>> listCompaniesByLocation(
            @RequestParam(required = false) String province,
            @RequestParam(required = false) String city) {
        List<CompanyResponse> responses = companyApplicationService.listCompaniesByLocation(province, city);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/effective")
    @Operation(summary = "获取所有生效公司", description = "获取所有生效状态的公司列表")
    public ResponseEntity<Result<List<CompanyResponse>>> listEffectiveCompanies() {
        List<CompanyResponse> responses = companyApplicationService.listEffectiveCompanies();
        return ResponseEntity.ok(Result.success(responses));
    }
}
