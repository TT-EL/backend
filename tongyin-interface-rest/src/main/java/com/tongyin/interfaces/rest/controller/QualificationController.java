package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.qualification.dto.CreateQualificationRequest;
import com.tongyin.application.qualification.dto.QualificationResponse;
import com.tongyin.application.qualification.dto.UpdateQualificationRequest;
import com.tongyin.application.qualification.service.QualificationApplicationService;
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
@RequestMapping("/api/qualifications")
@Tag(name = "资质管理", description = "资质信息管理接口")
public class QualificationController {

    private final QualificationApplicationService qualificationApplicationService;

    public QualificationController(QualificationApplicationService qualificationApplicationService) {
        this.qualificationApplicationService = qualificationApplicationService;
    }

    @PostMapping
    @Operation(summary = "创建资质", description = "创建新的资质信息")
    public ResponseEntity<Result<QualificationResponse>> createQualification(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateQualificationRequest request) {
        String operator = userDetails.getUsername();
        QualificationResponse response = qualificationApplicationService.createQualification(request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{qualificationId}")
    @Operation(summary = "获取资质信息", description = "根据资质ID获取资质详细信息")
    public ResponseEntity<Result<QualificationResponse>> getQualificationById(@PathVariable Long qualificationId) {
        QualificationResponse response = qualificationApplicationService.getQualificationById(qualificationId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/cert-no/{certNo}")
    @Operation(summary = "根据证书编号获取资质信息", description = "根据证书编号获取资质详细信息")
    public ResponseEntity<Result<QualificationResponse>> getQualificationByCertNo(@PathVariable String certNo) {
        QualificationResponse response = qualificationApplicationService.getQualificationByCertNo(certNo);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{qualificationId}")
    @Operation(summary = "更新资质信息", description = "更新资质的基本信息")
    public ResponseEntity<Result<QualificationResponse>> updateQualification(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId,
            @Valid @RequestBody UpdateQualificationRequest request) {
        String operator = userDetails.getUsername();
        QualificationResponse response = qualificationApplicationService.updateQualification(qualificationId, request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{qualificationId}/status")
    @Operation(summary = "更新证书状态", description = "更新资质的证书状态")
    public ResponseEntity<Result<QualificationResponse>> updateCertStatus(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId,
            @RequestParam String certStatus) {
        String operator = userDetails.getUsername();
        QualificationResponse response = qualificationApplicationService.updateCertStatus(qualificationId, certStatus, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{qualificationId}/expire")
    @Operation(summary = "标记为已逾期", description = "将资质标记为已逾期状态")
    public ResponseEntity<Result<Void>> markAsExpired(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId) {
        String operator = userDetails.getUsername();
        qualificationApplicationService.markAsExpired(qualificationId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{qualificationId}/cancel")
    @Operation(summary = "注销资质", description = "将资质标记为注销状态")
    public ResponseEntity<Result<Void>> markAsCancelled(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId) {
        String operator = userDetails.getUsername();
        qualificationApplicationService.markAsCancelled(qualificationId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{qualificationId}/start-change")
    @Operation(summary = "开始变更", description = "将资质状态变更为变更中")
    public ResponseEntity<Result<Void>> startChange(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId) {
        String operator = userDetails.getUsername();
        qualificationApplicationService.startChange(qualificationId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{qualificationId}/complete-change")
    @Operation(summary = "完成变更", description = "完成资质变更，状态恢复为正常")
    public ResponseEntity<Result<Void>> completeChange(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId) {
        String operator = userDetails.getUsername();
        qualificationApplicationService.completeChange(qualificationId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/{qualificationId}")
    @Operation(summary = "删除资质", description = "软删除指定资质")
    public ResponseEntity<Result<Void>> deleteQualification(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationId) {
        String operator = userDetails.getUsername();
        qualificationApplicationService.deleteQualification(qualificationId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping
    @Operation(summary = "获取所有资质列表", description = "获取所有资质信息列表")
    public ResponseEntity<Result<List<QualificationResponse>>> listAllQualifications() {
        List<QualificationResponse> responses = qualificationApplicationService.listAllQualifications();
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/company/{companyId}")
    @Operation(summary = "根据公司ID查询资质", description = "根据公司ID查询资质列表")
    public ResponseEntity<Result<List<QualificationResponse>>> listQualificationsByCompanyId(
            @PathVariable Long companyId) {
        List<QualificationResponse> responses = qualificationApplicationService.listQualificationsByCompanyId(companyId);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/status/{certStatus}")
    @Operation(summary = "根据状态查询资质", description = "根据证书状态查询资质列表")
    public ResponseEntity<Result<List<QualificationResponse>>> listQualificationsByStatus(
            @PathVariable String certStatus) {
        List<QualificationResponse> responses = qualificationApplicationService.listQualificationsByStatus(certStatus);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/company/{companyId}/status/{certStatus}")
    @Operation(summary = "根据公司ID和状态查询资质", description = "根据公司ID和证书状态查询资质列表")
    public ResponseEntity<Result<List<QualificationResponse>>> listQualificationsByCompanyIdAndStatus(
            @PathVariable Long companyId,
            @PathVariable String certStatus) {
        List<QualificationResponse> responses = qualificationApplicationService.listQualificationsByCompanyIdAndStatus(companyId, certStatus);
        return ResponseEntity.ok(Result.success(responses));
    }
}
