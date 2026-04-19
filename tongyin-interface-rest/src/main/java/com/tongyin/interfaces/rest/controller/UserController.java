package com.tongyin.interfaces.rest.controller;

import com.tongyin.application.user.dto.*;
import com.tongyin.application.user.service.UserApplicationService;
import com.tongyin.common.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Tag(name = "用户管理", description = "用户注册、登录、信息管理等接口")
public class UserController {

    private final UserApplicationService userApplicationService;

    public UserController(UserApplicationService userApplicationService) {
        this.userApplicationService = userApplicationService;
    }

    @PostMapping("/register")
    @Operation(summary = "用户注册", description = "注册新用户账号")
    public ResponseEntity<Result<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse response = userApplicationService.register(request);
        return ResponseEntity.ok(Result.success(response));
    }

    @PostMapping("/login")
    @Operation(summary = "用户登录", description = "用户登录获取访问令牌")
    public ResponseEntity<Result<LoginResponse>> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = userApplicationService.login(request);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/me")
    @Operation(summary = "获取当前用户信息", description = "获取当前登录用户的详细信息")
    public ResponseEntity<Result<UserResponse>> getCurrentUser(@AuthenticationPrincipal UserDetails userDetails) {
        Long userId = Long.parseLong(userDetails.getUsername());
        UserResponse response = userApplicationService.getUserInfo(userId);
        return ResponseEntity.ok(Result.success(response));
    }

    @GetMapping("/{userId}")
    @Operation(summary = "获取用户信息", description = "根据用户ID获取用户信息")
    public ResponseEntity<Result<UserResponse>> getUserInfo(@PathVariable Long userId) {
        UserResponse response = userApplicationService.getUserInfo(userId);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/me")
    @Operation(summary = "更新当前用户信息", description = "更新当前登录用户的昵称和头像")
    public ResponseEntity<Result<UserResponse>> updateCurrentUser(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody UpdateUserRequest request) {
        Long userId = Long.parseLong(userDetails.getUsername());
        UserResponse response = userApplicationService.updateUserInfo(userId, request);
        return ResponseEntity.ok(Result.success(response));
    }

    @PutMapping("/me/password")
    @Operation(summary = "修改密码", description = "修改当前登录用户的密码")
    public ResponseEntity<Result<Void>> changePassword(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody ChangePasswordRequest request) {
        Long userId = Long.parseLong(userDetails.getUsername());
        userApplicationService.changePassword(userId, request);
        return ResponseEntity.ok(Result.success());
    }

    @DeleteMapping("/me")
    @Operation(summary = "注销账号", description = "停用当前登录用户的账号")
    public ResponseEntity<Result<Void>> deactivateUser(@AuthenticationPrincipal UserDetails userDetails) {
        Long userId = Long.parseLong(userDetails.getUsername());
        userApplicationService.deactivateUser(userId);
        return ResponseEntity.ok(Result.success());
    }
}
