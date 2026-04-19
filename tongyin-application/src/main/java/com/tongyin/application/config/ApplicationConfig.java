package com.tongyin.application.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * 应用层配置类。
 * <p>
 * 通过{@link ComponentScan}扫描com.tongyin.application包下的所有Spring组件，
 * 实现应用层Bean的自动注册与装配，是DDD架构中应用层的入口配置。
 * </p>
 *
 * @author tongyin
 */
@Configuration
@ComponentScan(basePackages = "com.tongyin.application")
public class ApplicationConfig {
}
