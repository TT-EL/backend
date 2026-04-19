package com.tongyin.domain.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 领域层配置类。
 * <p>
 * 通过{@link ComponentScan}扫描com.tongyin.domain包下的所有Spring组件，
 * 实现领域层Bean的自动注册与装配，是DDD架构中领域层的入口配置。
 * </p>
 *
 * @author tongyin
 */
@Configuration
@ComponentScan(basePackages = "com.tongyin.domain")
public class DomainConfig {
}
