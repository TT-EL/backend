package com.tongyin.application.user.service;

/**
 * JWT令牌服务接口
 * <p>
 * 定义JWT令牌的生成、解析和验证操作。
 * 用于用户认证和授权场景，提供无状态的令牌管理能力。
 * </p>
 */
public interface JwtService {

    /**
     * 生成JWT令牌
     *
     * @param userId   用户ID
     * @param username 用户名
     * @return 生成的JWT令牌字符串
     */
    String generateToken(Long userId, String username);

    /**
     * 从令牌中解析用户ID
     *
     * @param token JWT令牌
     * @return 用户ID
     */
    Long getUserIdFromToken(String token);

    /**
     * 从令牌中解析用户名
     *
     * @param token JWT令牌
     * @return 用户名
     */
    String getUsernameFromToken(String token);

    /**
     * 验证令牌是否有效
     *
     * @param token JWT令牌
     * @return 令牌有效返回true，否则返回false
     */
    boolean validateToken(String token);

    /**
     * 获取令牌的过期时间
     *
     * @return 过期时间（秒）
     */
    long getExpirationTime();
}
