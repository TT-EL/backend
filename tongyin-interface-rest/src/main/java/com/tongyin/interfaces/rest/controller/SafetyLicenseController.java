package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.safetylicense.dto.CreateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.dto.SafetyLicenseResponse;
import com.tongyin.application.safetylicense.dto.UpdateSafetyLicenseRequest;
import com.tongyin.application.safetylicense.service.SafetyLicenseApplicationService;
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
@RequestMapping("/api/safety-licenses")
@Tag(name = "安全许可证管理", description = "安全许可证信息管理接口")
public class SafetyLicenseController {

    private final SafetyLicenseApplicationService safetyLicenseApplicationService;

    public SafetyLicenseController(SafetyLicenseApplicationService safetyLicenseApplicationService) {
        this.safetyLicenseApplicationService = safetyLicenseApplicationService;
    }

    @PostMapping
    @Operation(summary = "创建安全许可证", description = "创建新的安全许可证信息")
    public ResponseEntity<Result<SafetyLicenseResponse>> createSafetyLicense(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateSafetyLicenseRequest request) {
        String operator = userDetails.getUsername();
        SafetyLicenseResponse response = safetyLicenseApplicationService.createSafetyLicense(request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{safetyLicenseId}")
    @Operation(summary = "获取安全许可证信息", description = "根据ID获取安全许可证详细信息")
    public ResponseEntity<Result<SafetyLicenseResponse>> getSafetyLicenseById(@PathVariable Long safetyLicenseId) {
        SafetyLicenseResponse response = safetyLicenseApplicationService.getSafetyLicenseById(safetyLicenseId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/license-no/{licenseNo}")
    @Operation(summary = "根据许可证编号获取信息", description = "根据许可证编号获取安全许可证详细信息")
    public ResponseEntity<Result<SafetyLicenseResponse>> getSafetyLicenseByLicenseNo(@PathVariable String licenseNo) {
        SafetyLicenseResponse response = safetyLicenseApplicationService.getSafetyLicenseByLicenseNo(licenseNo);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{safetyLicenseId}")
    @Operation(summary = "更新安全许可证信息", description = "更新安全许可证的基本信息")
    public ResponseEntity<Result<SafetyLicenseResponse>> updateSafetyLicense(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId,
            @Valid @RequestBody UpdateSafetyLicenseRequest request) {
        String operator = userDetails.getUsername();
        SafetyLicenseResponse response = safetyLicenseApplicationService.updateSafetyLicense(safetyLicenseId, request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{safetyLicenseId}/status")
    @Operation(summary = "更新许可证状态", description = "更新安全许可证的状态")
    public ResponseEntity<Result<SafetyLicenseResponse>> updateLicenseStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId,
            @RequestParam String status) {
        String operator = userDetails.getUsername();
        SafetyLicenseResponse response = safetyLicenseApplicationService.updateLicenseStatus(safetyLicenseId, status, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{safetyLicenseId}/expired")
    @Operation(summary = "标记为已过期", description = "将安全许可证标记为已过期状态")
    public ResponseEntity<Result<Void>> markAsExpired(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId) {
        String operator = userDetails.getUsername();
        safetyLicenseApplicationService.markAsExpired(safetyLicenseId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{safetyLicenseId}/revoked")
    @Operation(summary = "标记为被吊销", description = "将安全许可证标记为被吊销状态")
    public ResponseEntity<Result<Void>> markAsRevoked(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId) {
        String operator = userDetails.getUsername();
        safetyLicenseApplicationService.markAsRevoked(safetyLicenseId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{safetyLicenseId}/extending")
    @Operation(summary = "标记为延期中", description = "将安全许可证标记为延期中状态")
    public ResponseEntity<Result<Void>> markAsExtending(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId) {
        String operator = userDetails.getUsername();
        safetyLicenseApplicationService.markAsExtending(safetyLicenseId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{safetyLicenseId}/normal")
    @Operation(summary = "标记为正常", description = "将安全许可证标记为正常状态")
    public ResponseEntity<Result<Void>> markAsNormal(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId) {
        String operator = userDetails.getUsername();
        safetyLicenseApplicationService.markAsNormal(safetyLicenseId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/{safetyLicenseId}")
    @Operation(summary = "删除安全许可证", description = "软删除指定安全许可证")
    public ResponseEntity<Result<Void>> deleteSafetyLicense(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long safetyLicenseId) {
        String operator = userDetails.getUsername();
        safetyLicenseApplicationService.deleteSafetyLicense(safetyLicenseId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping
    @Operation(summary = "获取所有安全许可证列表", description = "获取所有安全许可证信息列表")
    public ResponseEntity<Result<List<SafetyLicenseResponse>>> listAllSafetyLicenses() {
        List<SafetyLicenseResponse> responses = safetyLicenseApplicationService.listAllSafetyLicenses();
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/company/{companyId}")
    @Operation(summary = "根据公司ID查询安全许可证", description = "根据公司ID查询安全许可证列表")
    public ResponseEntity<Result<List<SafetyLicenseResponse>>> listSafetyLicensesByCompanyId(
            @PathVariable Long companyId) {
        List<SafetyLicenseResponse> responses = safetyLicenseApplicationService.listSafetyLicensesByCompanyId(companyId);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态查询安全许可证", description = "根据状态查询安全许可证列表")
    public ResponseEntity<Result<List<SafetyLicenseResponse>>> listSafetyLicensesByStatus(
            @PathVariable String status) {
        List<SafetyLicenseResponse> responses = safetyLicenseApplicationService.listSafetyLicensesByStatus(status);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/expired")
    @Operation(summary = "获取已过期的安全许可证", description = "获取所有已过期的安全许可证列表")
    public ResponseEntity<Result<List<SafetyLicenseResponse>>> listExpiredSafetyLicenses() {
        List<SafetyLicenseResponse> responses = safetyLicenseApplicationService.listExpiredSafetyLicenses();
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/expiring-soon")
    @Operation(summary = "获取即将过期的安全许可证", description = "获取即将过期的安全许可证列表")
    public ResponseEntity<Result<List<SafetyLicenseResponse>>> listExpiringSoonSafetyLicenses(
            @RequestParam(defaultValue = "30") int days) {
        List<SafetyLicenseResponse> responses = safetyLicenseApplicationService.listExpiringSoonSafetyLicenses(days);
        return ResponseEntity.ok(Result.success(responses));
    }

    @PostMapping("/check-expiration")
    @Operation(summary = "检查并标记过期许可证", description = "批量检查并标记所有已过期的安全许可证")
    public ResponseEntity<Result<Void>> checkAndMarkExpiredLicenses() {
        safetyLicenseApplicationService.checkAndMarkExpiredLicenses();
        return ResponseEntity.ok(Result.success());
    }
}
