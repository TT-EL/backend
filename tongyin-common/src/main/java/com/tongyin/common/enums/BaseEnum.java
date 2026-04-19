package com.tongyin.common.enums;

/**
 * 枚举基类接口。
 * <p>
 * 为所有枚举类型提供统一的接口规范，确保枚举实现具有
 * 获取编码（code）和描述（desc）的能力。
 * </p>
 *
 * <h3>设计目的：</h3>
 * <ul>
 *     <li>统一枚举类型的行为规范</li>
 *     <li>便于枚举值的序列化和反序列化</li>
 *     <li>提供枚举值与数据库字段的映射支持</li>
 *     <li>便于前端展示枚举描述信息</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>
 * public enum UserStatus implements BaseEnum&lt;Integer&gt; {
 *     ACTIVE(1, "激活"),
 *     INACTIVE(0, "停用");
 *
 *     private final Integer code;
 *     private final String desc;
 *
 *     UserStatus(Integer code, String desc) {
 *         this.code = code;
 *         this.desc = desc;
 *     }
 *
 *     &#64;Override
 *     public Integer getCode() {
 *         return this.code;
 *     }
 *
 *     &#64;Override
 *     public String getDesc() {
 *         return this.desc;
 *     }
 * }
 * </pre>
 *
 * @param <T> 枚举编码的类型，通常为Integer或String
 * @author tongyin
 * @since 1.0.0
 */
public interface BaseEnum<T> {

    /**
     * 获取枚举编码。
     * <p>
     * 编码用于数据库存储、API传输等场景，
     * 通常为数字或字符串类型的唯一标识。
     * </p>
     *
     * @return 枚举编码值
     */
    T getCode();

    /**
     * 获取枚举描述。
     * <p>
     * 描述用于界面展示、日志记录等场景，
     * 提供枚举值的人类可读说明。
     * </p>
     *
     * @return 枚举描述信息
     */
    String getDesc();
}