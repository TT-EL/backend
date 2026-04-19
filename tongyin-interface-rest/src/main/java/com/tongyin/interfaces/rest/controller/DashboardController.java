package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.dashboard.dto.AnnouncementResponse;
import com.tongyin.application.dashboard.dto.DashboardStatsResponse;
import com.tongyin.application.dashboard.dto.TodoResponse;
import com.tongyin.application.dashboard.service.DashboardApplicationService;
import com.tongyin.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "仪表盘管理", description = "仪表盘公告、待办事项等接口")
public class DashboardController {

    private final DashboardApplicationService dashboardApplicationService;

    public DashboardController(DashboardApplicationService dashboardApplicationService) {
        this.dashboardApplicationService = dashboardApplicationService;
    }

    @GetMapping("/stats")
    @Operation(summary = "获取统计数据", description = "获取仪表盘各项统计数据")
    public ResponseEntity<Result<DashboardStatsResponse>> getStats() {
        DashboardStatsResponse stats = dashboardApplicationService.getStats();
        return ResponseEntity.ok(Result.success(stats));
    }

    @GetMapping("/announcements")
    @Operation(summary = "获取公告列表", description = "获取系统公告列表")
    public ResponseEntity<Result<List<AnnouncementResponse>>> getAnnouncements(
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) Boolean unreadOnly) {
        List<AnnouncementResponse> announcements = dashboardApplicationService.getAnnouncements(limit, unreadOnly);
        return ResponseEntity.ok(Result.success(announcements));
    }

    @PutMapping("/announcements/{id}/read")
    @Operation(summary = "标记公告已读", description = "标记指定公告为已读")
    public ResponseEntity<Result<Void>> markAnnouncementRead(@PathVariable Long id) {
        dashboardApplicationService.markAnnouncementAsRead(id);
        return ResponseEntity.ok(Result.success());
    }

    @PutMapping("/announcements/read-all")
    @Operation(summary = "标记全部公告已读", description = "标记所有公告为已读")
    public ResponseEntity<Result<Void>> markAllAnnouncementsRead() {
        dashboardApplicationService.markAllAnnouncementsAsRead();
        return ResponseEntity.ok(Result.success());
    }

    @GetMapping("/todos")
    @Operation(summary = "获取待办列表", description = "获取用户待办事项列表")
    public ResponseEntity<Result<List<TodoResponse>>> getTodos(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam(required = false) Integer limit,
            @RequestParam(required = false) Boolean uncompletedOnly) {
        // TODO: 从 userDetails 获取用户ID
        Long userId = 1L; // 暂时使用默认用户ID
        List<TodoResponse> todos = dashboardApplicationService.getTodos(userId, limit, uncompletedOnly);
        return ResponseEntity.ok(Result.success(todos));
    }

    @PutMapping("/todos/{id}/complete")
    @Operation(summary = "完成待办", description = "标记待办事项为已完成")
    public ResponseEntity<Result<Void>> completeTodo(@PathVariable Long id) {
        dashboardApplicationService.completeTodo(id);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/todos/{id}")
    @Operation(summary = "删除待办", description = "删除指定待办事项")
    public ResponseEntity<Result<Void>> deleteTodo(@PathVariable Long id) {
        dashboardApplicationService.deleteTodo(id);
        return ResponseEntity.ok(Result.success());
    }
}