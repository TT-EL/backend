package com.tongyin.application.user.service.impl;

import com.tongyin.application.user.dto.*;
import com.tongyin.application.user.service.JwtService;
import com.tongyin.application.user.service.UserApplicationService;
import com.tongyin.domain.user.model.User;
import com.tongyin.domain.user.service.UserDomainService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户应用服务实现
 * <p>
 * 编排用户注册、登录、信息管理等业务流程。
 * 作为DDD应用层的核心实现，负责协调领域服务、JWT服务和密码编码器之间的交互，
 * 并处理领域模型与DTO之间的转换。
 * </p>
 */
@Service
public class UserApplicationServiceImpl implements UserApplicationService {

    /** 用户领域服务，处理核心业务逻辑 */
    private final UserDomainService userDomainService;

    /** 密码编码器，用于密码加密和验证 */
    private final UserDomainService.PasswordEncoder passwordEncoder;

    /** JWT令牌服务，用于令牌的生成和解析 */
    private final JwtService jwtService;

    /**
     * 构造用户应用服务实现
     *
     * @param userDomainService 用户领域服务
     * @param passwordEncoder   密码编码器
     * @param jwtService        JWT令牌服务
     */
    public UserApplicationServiceImpl(UserDomainService userDomainService,
                                      UserDomainService.PasswordEncoder passwordEncoder,
                                      JwtService jwtService) {
        this.userDomainService = userDomainService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    /**
     * 用户注册
     * <p>
     * 对密码进行编码后调用领域服务完成注册，返回用户信息响应。
     * </p>
     *
     * @param request 注册请求DTO
     * @return 注册成功的用户信息响应
     */
    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        User user = userDomainService.register(
                request.getUsername(),
                encodedPassword,
                request.getEmail(),
                request.getPhone(),
                request.getNickname()
        );
        return toUserResponse(user);
    }

    /**
     * 用户登录
     * <p>
     * 通过领域服务验证用户身份，生成JWT令牌并构建登录响应。
     * </p>
     *
     * @param request 登录请求DTO
     * @return 登录响应，包含JWT令牌和用户信息
     */
    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userDomainService.login(request.getUsername(), request.getPassword(), passwordEncoder);
        String token = jwtService.generateToken(user.getId(), user.getUsername());
        
        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .expiresIn(jwtService.getExpirationTime())
                .user(toUserResponse(user))
                .build();
    }

    /**
     * 获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息响应
     */
    @Override
    public UserResponse getUserInfo(Long userId) {
        User user = userDomainService.getUserInfo(userId);
        return toUserResponse(user);
    }

    /**
     * 更新用户资料
     *
     * @param userId  用户ID
     * @param request 更新用户请求DTO
     * @return 更新后的用户信息响应
     */
    @Override
    @Transactional
    public UserResponse updateUserInfo(Long userId, UpdateUserRequest request) {
        User user = userDomainService.updateUserInfo(userId, request.getNickname(), request.getAvatar());
        return toUserResponse(user);
    }

    /**
     * 修改密码
     *
     * @param userId  用户ID
     * @param request 修改密码请求DTO
     */
    @Override
    @Transactional
    public void changePassword(Long userId, ChangePasswordRequest request) {
        userDomainService.changePassword(userId, request.getOldPassword(), request.getNewPassword(), passwordEncoder);
    }

    /**
     * 停用用户
     *
     * @param userId 用户ID
     */
    @Override
    @Transactional
    public void deactivateUser(Long userId) {
        userDomainService.deactivateUser(userId);
    }

    /**
     * 将用户领域模型转换为用户响应DTO
     *
     * @param user 用户领域模型
     * @return 用户信息响应DTO
     */
    private UserResponse toUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .phone(user.getPhone())
                .nickname(user.getNickname())
                .avatar(user.getAvatar())
                .status(user.getStatus() != null ? user.getStatus().name() : null)
                .build();
    }
}
