package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.qualificationdetail.dto.CreateQualificationDetailRequest;
import com.tongyin.application.qualificationdetail.dto.QualificationDetailResponse;
import com.tongyin.application.qualificationdetail.dto.UpdateQualificationDetailRequest;
import com.tongyin.application.qualificationdetail.service.QualificationDetailApplicationService;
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
@RequestMapping("/api/qualification-details")
@Tag(name = "资质明细管理", description = "资质明细信息管理接口")
public class QualificationDetailController {

    private final QualificationDetailApplicationService applicationService;

    public QualificationDetailController(QualificationDetailApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    @Operation(summary = "创建资质明细", description = "创建新的资质明细信息")
    public ResponseEntity<Result<QualificationDetailResponse>> create(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody CreateQualificationDetailRequest request) {
        String operator = userDetails.getUsername();
        QualificationDetailResponse response = applicationService.create(request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{qualificationDetailId}")
    @Operation(summary = "获取资质明细", description = "根据ID获取资质明细详细信息")
    public ResponseEntity<Result<QualificationDetailResponse>> getById(@PathVariable Long qualificationDetailId) {
        QualificationDetailResponse response = applicationService.getById(qualificationDetailId);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{qualificationDetailId}")
    @Operation(summary = "更新资质明细", description = "更新资质明细信息")
    public ResponseEntity<Result<QualificationDetailResponse>> update(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationDetailId,
            @Valid @RequestBody UpdateQualificationDetailRequest request) {
        String operator = userDetails.getUsername();
        QualificationDetailResponse response = applicationService.update(qualificationDetailId, request, operator);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/{qualificationDetailId}/primary")
    @Operation(summary = "设置为主项", description = "将指定资质明细设置为主项资质")
    public ResponseEntity<Result<Void>> setAsPrimary(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationDetailId) {
        String operator = userDetails.getUsername();
        applicationService.setAsPrimary(qualificationDetailId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/{qualificationDetailId}")
    @Operation(summary = "删除资质明细", description = "软删除指定资质明细")
    public ResponseEntity<Result<Void>> delete(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long qualificationDetailId) {
        String operator = userDetails.getUsername();
        applicationService.delete(qualificationDetailId, operator);
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping("/qualification/{qualificationId}")
    @Operation(summary = "根据资质ID查询明细", description = "获取指定资质下的所有明细")
    public ResponseEntity<Result<List<QualificationDetailResponse>>> listByQualificationId(
            @PathVariable Long qualificationId) {
        List<QualificationDetailResponse> responses = applicationService.listByQualificationId(qualificationId);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/seq-code/{seqCode}")
    @Operation(summary = "根据资质序列查询", description = "根据资质序列(A/B/C)查询明细列表")
    public ResponseEntity<Result<List<QualificationDetailResponse>>> listBySeqCode(
            @PathVariable String seqCode) {
        List<QualificationDetailResponse> responses = applicationService.listBySeqCode(seqCode);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/level-code/{levelCode}")
    @Operation(summary = "根据资质级别查询", description = "根据资质级别(0/1/2/3)查询明细列表")
    public ResponseEntity<Result<List<QualificationDetailResponse>>> listByLevelCode(
            @PathVariable String levelCode) {
        List<QualificationDetailResponse> responses = applicationService.listByLevelCode(levelCode);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping("/qualification/{qualificationId}/seq-code/{seqCode}")
    @Operation(summary = "根据资质ID和序列查询", description = "获取指定资质下特定序列的明细")
    public ResponseEntity<Result<List<QualificationDetailResponse>>> listByQualificationIdAndSeqCode(
            @PathVariable Long qualificationId,
            @PathVariable String seqCode) {
        List<QualificationDetailResponse> responses = applicationService.listByQualificationIdAndSeqCode(qualificationId, seqCode);
        return ResponseEntity.ok(Result.success(responses));
    }

    @GetMapping
    @Operation(summary = "获取所有资质明细", description = "获取所有资质明细列表")
    public ResponseEntity<Result<List<QualificationDetailResponse>>> listAll() {
        List<QualificationDetailResponse> responses = applicationService.listAll();
        return ResponseEntity.ok(Result.success(responses));
    }
}
