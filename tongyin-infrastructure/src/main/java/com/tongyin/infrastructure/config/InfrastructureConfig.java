package com.tongyin.infrastructure.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 基础设施层配置类。
 * <p>
 * 通过{@link ComponentScan}扫描com.tongyin.infrastructure包下的所有Spring组件，
 * 实现基础设施层Bean的自动注册与装配，是DDD架构中基础设施层的入口配置。
 * </p>
 *
 * @author tongyin
 */
@Configuration
@ComponentScan(basePackages = "com.tongyin.infrastructure")
public class InfrastructureConfig {
}
