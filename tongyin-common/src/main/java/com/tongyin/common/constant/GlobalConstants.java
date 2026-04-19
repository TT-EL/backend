package com.tongyin.common.constant;

/**
 * 全局常量类。
 * <p>
 * 提供系统级别的常量定义，包括编码格式、响应码、分页参数、
 * JWT令牌配置等。所有常量均使用final修饰，确保不可变性。
 * </p>
 *
 * <ul>
 *     <li>编码格式：UTF-8等</li>
 *     <li>响应状态码：成功码200、错误码500等</li>
 *     <li>分页参数：默认页码、默认页大小、最大页大小</li>
 *     <li>认证相关：Bearer前缀、Authorization请求头、JWT过期时间</li>
 * </ul>
 *
 * @author tongyin
 * @since 1.0.0
 */
public final class GlobalConstants {

    /**
     * UTF-8字符编码。
     */
    public static final String UTF8 = "UTF-8";

    /**
     * 成功响应码。
     */
    public static final String SUCCESS_CODE = "200";

    /**
     * 错误响应码。
     */
    public static final String ERROR_CODE = "500";

    /**
     * 默认页码，用于分页查询。
     */
    public static final Integer DEFAULT_PAGE_NUM = 1;

    /**
     * 默认页大小，用于分页查询。
     */
    public static final Integer DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大页大小，防止一次性查询过多数据。
     */
    public static final Integer MAX_PAGE_SIZE = 1000;

    /**
     * Bearer认证前缀，用于JWT令牌认证。
     */
    public static final String BEARER_PREFIX = "Bearer ";

    /**
     * Authorization请求头名称。
     */
    public static final String AUTHORIZATION_HEADER = "Authorization";

    /**
     * JWT令牌过期时间（毫秒），默认24小时。
     */
    public static final Long JWT_EXPIRATION = 86400000L;

    /**
     * 私有构造方法，防止实例化。
     * 常量类不应被实例化，所有成员均为静态常量。
     *
     * @throws UnsupportedOperationException 当尝试实例化时抛出
     */
    private GlobalConstants() {
        throw new UnsupportedOperationException("Constants class cannot be instantiated");
    }
}