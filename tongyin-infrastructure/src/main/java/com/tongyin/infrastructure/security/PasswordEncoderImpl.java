package com.tongyin.infrastructure.security;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 密码编码器实现
 * <p>
 * 基于Spring Security的BCryptPasswordEncoder实现领域层定义的密码编码器接口。
 * 作为DDD中端口-适配器模式的适配器，将BCrypt加密能力适配到领域层的密码编码器端口。
 * </p>
 */
@Component
public class PasswordEncoderImpl implements com.tongyin.domain.user.service.UserDomainService.PasswordEncoder {

    /** BCrypt密码编码器委托实例 */
    private final BCryptPasswordEncoder delegate = new BCryptPasswordEncoder();

    /**
     * 使用BCrypt算法对原始密码进行编码
     *
     * @param rawPassword 原始密码
     * @return BCrypt编码后的密码字符串
     */
    @Override
    public String encode(CharSequence rawPassword) {
        return delegate.encode(rawPassword);
    }

    /**
     * 验证原始密码与BCrypt编码密码是否匹配
     *
     * @param rawPassword     原始密码
     * @param encodedPassword BCrypt编码后的密码
     * @return 匹配返回true，不匹配返回false
     */
    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return delegate.matches(rawPassword, encodedPassword);
    }
}
