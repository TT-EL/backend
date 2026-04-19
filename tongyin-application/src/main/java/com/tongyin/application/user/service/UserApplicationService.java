package com.tongyin.application.user.service;

import com.tongyin.application.user.dto.*;
import com.tongyin.domain.user.model.User;
import com.tongyin.domain.user.service.UserDomainService;

/**
 * 用户应用服务接口
 * <p>
 * 定义用户相关的业务用例，属于DDD应用层的核心接口。
 * 负责编排用户注册、登录、信息管理、密码变更等业务流程，
 * 协调领域服务与基础设施服务之间的交互。
 * </p>
 */
public interface UserApplicationService {

    /**
     * 用户注册
     *
     * @param request 注册请求DTO
     * @return 注册成功的用户信息响应
     */
    UserResponse register(RegisterRequest request);

    /**
     * 用户登录
     *
     * @param request 登录请求DTO
     * @return 登录响应，包含JWT令牌和用户信息
     */
    LoginResponse login(LoginRequest request);

    /**
     * 获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息响应
     */
    UserResponse getUserInfo(Long userId);

    /**
     * 更新用户资料
     *
     * @param userId  用户ID
     * @param request 更新用户请求DTO
     * @return 更新后的用户信息响应
     */
    UserResponse updateUserInfo(Long userId, UpdateUserRequest request);

    /**
     * 修改密码
     *
     * @param userId  用户ID
     * @param request 修改密码请求DTO
     */
    void changePassword(Long userId, ChangePasswordRequest request);

    /**
     * 停用用户
     *
     * @param userId 用户ID
     */
    void deactivateUser(Long userId);
}
