package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.certificate.dto.CertificateMetricsResponse;
import com.tongyin.application.certificate.dto.CertificateResponse;
import com.tongyin.application.certificate.dto.CreateCertificateRequest;
import com.tongyin.application.certificate.dto.UpdateCertificateRequest;
import com.tongyin.application.certificate.service.CertificateApplicationService;
import com.tongyin.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@Tag(name = "证书管理", description = "证书信息管理接口")
public class CertificateController {

    private final CertificateApplicationService certificateApplicationService;

    public CertificateController(CertificateApplicationService certificateApplicationService) {
        this.certificateApplicationService = certificateApplicationService;
    }

    @GetMapping("/metrics")
    @Operation(summary = "获取证书状态统计指标", description = "获取正常、即将过期、已过期证书的数量统计")
    public ResponseEntity<Result<CertificateMetricsResponse>> getCertificateMetrics() {
        CertificateMetricsResponse response = certificateApplicationService.getCertificateMetrics();
        return ResponseEntity.ok(Result.success(response));
    }

    @PostMapping
    @Operation(summary = "创建证书", description = "创建新的证书信息")
    public ResponseEntity<Result<CertificateResponse>> createCertificate(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateCertificateRequest request) {
        String operator = userDetails.getUsername();
        CertificateResponse response = certificateApplicationService.createCertificate(request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{certificateId}")
    @Operation(summary = "获取证书信息", description = "根据证书ID获取证书详细信息")
    public ResponseEntity<Result<CertificateResponse>> getCertificateById(@PathVariable Long certificateId) {
        CertificateResponse response = certificateApplicationService.getCertificateById(certificateId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/cert-id/{certId}")
    @Operation(summary = "根据证书唯一标识获取证书信息", description = "根据证书UUID获取证书详细信息")
    public ResponseEntity<Result<CertificateResponse>> getCertificateByCertId(@PathVariable String certId) {
        CertificateResponse response = certificateApplicationService.getCertificateByCertId(certId);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{certificateId}")
    @Operation(summary = "更新证书信息", description = "更新证书的基本信息")
    public ResponseEntity<Result<CertificateResponse>> updateCertificate(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long certificateId,
            @Valid @RequestBody UpdateCertificateRequest request) {
        String operator = userDetails.getUsername();
        CertificateResponse response = certificateApplicationService.updateCertificate(certificateId, request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{certificateId}/renew")
    @Operation(summary = "续期证书", description = "续期证书并更新有效期")
    public ResponseEntity<Result<CertificateResponse>> renewCertificate(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long certificateId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate newExpireDate) {
        String operator = userDetails.getUsername();
        CertificateResponse response = certificateApplicationService.renewCertificate(certificateId, newExpireDate, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{certificateId}/start-renewal")
    @Operation(summary = "开始延续流程", description = "将证书状态改为延续中")
    public ResponseEntity<Result<CertificateResponse>> startRenewalProcess(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long certificateId) {
        String operator = userDetails.getUsername();
        CertificateResponse response = certificateApplicationService.startRenewalProcess(certificateId, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{certificateId}/revoke")
    @Operation(summary = "注销证书", description = "注销指定证书")
    public ResponseEntity<Result<Void>> revokeCertificate(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long certificateId) {
        String operator = userDetails.getUsername();
        certificateApplicationService.revokeCertificate(certificateId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/{certificateId}/confiscate")
    @Operation(summary = "标记证书为被扣证", description = "将证书状态改为被扣证")
    public ResponseEntity<Result<Void>> markCertificateAsConfiscated(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long certificateId) {
        String operator = userDetails.getUsername();
        certificateApplicationService.markCertificateAsConfiscated(certificateId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/{certificateId}")
    @Operation(summary = "删除证书", description = "软删除指定证书")
    public ResponseEntity<Result<Void>> deleteCertificate(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long certificateId) {
        String operator = userDetails.getUsername();
        certificateApplicationService.deleteCertificate(certificateId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping
    @Operation(summary = "获取所有证书列表", description = "获取所有证书信息列表")
    public ResponseEntity<Result<List<CertificateResponse>>> listAllCertificates() {
        List<CertificateResponse> responses = certificateApplicationService.listAllCertificates();
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/user/{globalUserId}")
    @Operation(summary = "根据人员ID查询证书", description = "根据人员全局ID查询其所有证书")
    public ResponseEntity<Result<List<CertificateResponse>>> listCertificatesByGlobalUserId(
            @PathVariable String globalUserId) {
        List<CertificateResponse> responses = certificateApplicationService.listCertificatesByGlobalUserId(globalUserId);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/type/{certType}")
    @Operation(summary = "根据证书类型查询证书", description = "根据证书类型查询证书列表")
    public ResponseEntity<Result<List<CertificateResponse>>> listCertificatesByCertType(
            @PathVariable String certType) {
        List<CertificateResponse> responses = certificateApplicationService.listCertificatesByCertType(certType);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "根据状态查询证书", description = "根据证书状态查询证书列表")
    public ResponseEntity<Result<List<CertificateResponse>>> listCertificatesByStatus(
            @PathVariable String status) {
        List<CertificateResponse> responses = certificateApplicationService.listCertificatesByStatus(status);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/user/{globalUserId}/type/{certType}")
    @Operation(summary = "根据人员和证书类型查询证书", description = "根据人员ID和证书类型联合查询证书列表")
    public ResponseEntity<Result<List<CertificateResponse>>> listCertificatesByUserAndType(
            @PathVariable String globalUserId,
            @PathVariable String certType) {
        List<CertificateResponse> responses = certificateApplicationService.listCertificatesByUserAndType(globalUserId, certType);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/expiring-soon")
    @Operation(summary = "查询即将过期的证书", description = "查询指定天数内即将过期的证书列表，默认30天")
    public ResponseEntity<Result<List<CertificateResponse>>> listExpiringSoonCertificates(
            @RequestParam(required = false, defaultValue = "30") Integer days) {
        List<CertificateResponse> responses = certificateApplicationService.listExpiringSoonCertificates(days);
        return ResponseEntity.ok(Result.success(responses));
    }
}
