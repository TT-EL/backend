package com.tongyin.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一API响应结果封装类。
 * <p>
 * 为所有REST API提供统一的响应格式，包含状态码、消息和数据三部分。
 * 支持泛型，可以包装任意类型的数据。
 * </p>
 *
 * <h3>响应格式：</h3>
 * <pre>
 * {
 *   "code": 200,
 *   "message": "success",
 *   "data": { ... }
 * }
 * </pre>
 *
 * <h3>使用示例：</h3>
 * <pre>
 * // 成功响应（无数据）
 * return Result.success();
 *
 * // 成功响应（有数据）
 * return Result.success(user);
 *
 * // 错误响应（使用默认错误码）
 * return Result.error("用户名已存在");
 *
 * // 错误响应（自定义错误码）
 * return Result.error(404, "用户不存在");
 * </pre>
 *
 * @param <T> 响应数据类型
 * @author tongyin
 * @since 1.0.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "统一响应结果")
public class Result<T> {

    /**
     * HTTP状态码。
     * <p>
     * 2xx表示成功，4xx表示客户端错误，5xx表示服务器错误。
     * </p>
     */
    @Schema(description = "状态码", example = "200")
    private int code;

    /**
     * 响应消息。
     * <p>
     * 对响应结果的简要说明，成功时通常为"success"，
     * 失败时为具体的错误信息。
     * </p>
     */
    @Schema(description = "消息", example = "success")
    private String message;

    /**
     * 响应数据。
     * <p>
     * 实际的业务数据，可以是对象、集合或基本类型。
     * 失败响应时通常为null。
     * </p>
     */
    @Schema(description = "数据")
    private T data;

    /**
     * 创建成功响应（无数据）。
     * <p>
     * 状态码默认为200，消息为"success"。
     * </p>
     *
     * @param <T> 数据类型
     * @return 成功响应结果
     */
    public static <T> Result<T> success() {
        return Result.<T>builder()
                .code(200)
                .message("success")
                .build();
    }

    /**
     * 创建成功响应（有数据）。
     * <p>
     * 状态码默认为200，消息为"success"。
     * </p>
     *
     * @param <T> 数据类型
     * @param data 响应数据
     * @return 成功响应结果
     */
    public static <T> Result<T> success(T data) {
        return Result.<T>builder()
                .code(200)
                .message("success")
                .data(data)
                .build();
    }

    /**
     * 创建错误响应（自定义错误码）。
     *
     * @param <T> 数据类型
     * @param code 错误码
     * @param message 错误消息
     * @return 错误响应结果
     */
    public static <T> Result<T> error(int code, String message) {
        return Result.<T>builder()
                .code(code)
                .message(message)
                .build();
    }

    /**
     * 创建错误响应（默认错误码500）。
     * <p>
     * 使用默认的服务器错误状态码500。
     * </p>
     *
     * @param <T> 数据类型
     * @param message 错误消息
     * @return 错误响应结果
     */
    public static <T> Result<T> error(String message) {
        return error(500, message);
    }
}