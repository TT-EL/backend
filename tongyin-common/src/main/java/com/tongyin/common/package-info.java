/**
 * 公共模块 - 提供全局通用的组件和配置。
 * <p>
 * 本模块是整个系统的基础模块，包含了以下内容：
 * </p>
 *
 * <h2>主要内容</h2>
 *
 * <h3>1. 常量定义</h3>
 * <ul>
 *     <li>{@link com.tongyin.common.constant.GlobalConstants GlobalConstants} - 全局常量</li>
 * </ul>
 *
 * <h3>2. 字符串池</h3>
 * <ul>
 *     <li>{@link com.tongyin.common.pool.StringPool StringPool} - 字符串常量池</li>
 * </ul>
 *
 * <h3>3. 枚举定义</h3>
 * <ul>
 *     <li>{@link com.tongyin.common.enums.BaseEnum BaseEnum} - 枚举基类接口</li>
 *     <li>{@link com.tongyin.common.enums.ResponseCode ResponseCode} - HTTP响应状态码</li>
 * </ul>
 *
 * <h3>4. 统一响应</h3>
 * <ul>
 *     <li>{@link com.tongyin.common.Result Result} - 统一响应结果封装</li>
 *     <li>{@link com.tongyin.common.GlobalExceptionHandler GlobalExceptionHandler} - 全局异常处理器</li>
 * </ul>
 *
 * <h3>5. 配置类</h3>
 * <ul>
 *     <li>{@link com.tongyin.common.config.MybatisPlusConfig MybatisPlusConfig} - MyBatis-Plus配置</li>
 * </ul>
 *
 * <h3>6. 类型转换器</h3>
 * <ul>
 *     <li>{@link com.tongyin.common.converter.JsonTypeHandler JsonTypeHandler} - JSON类型转换器</li>
 * </ul>
 *
 * <h2>依赖关系</h2>
 * <pre>
 * tongyin-common (基础模块)
 *     ↑
 * tongyin-domain (领域层)
 *     ↑
 * tongyin-application (应用层)
 *     ↑
 * tongyin-infrastructure (基础设施层)
 *     ↑
 * tongyin-interface-rest (接口层)
 *     ↑
 * tongyin-start (启动模块)
 * </pre>
 *
 * <h2>设计原则</h2>
 * <ul>
 *     <li>无状态：所有类均为无状态工具类或配置类</li>
 *     <li>高复用：提供通用的、可复用的组件</li>
 *     <li>零业务：不包含任何业务逻辑代码</li>
 *     <li>独立依赖：不依赖任何其他业务模块</li>
 * </ul>
 *
 * @author tongyin
 * @since 1.0.0
 */
package com.tongyin.common;
