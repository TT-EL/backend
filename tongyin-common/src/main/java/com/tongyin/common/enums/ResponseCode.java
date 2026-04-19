package com.tongyin.common.enums;

/**
 * HTTP响应状态码枚举。
 * <p>
 * 定义标准的HTTP响应状态码及其描述信息，
 * 实现了{@link BaseEnum}接口，统一枚举行为。
 * </p>
 *
 * <h3>状态码分类：</h3>
 * <ul>
 *     <li>2xx：成功响应（200、201、204）</li>
 *     <li>4xx：客户端错误（400、401、403、404、405、409）</li>
 *     <li>5xx：服务器错误（500、503）</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>
 * if (user == null) {
 *     return Result.error(ResponseCode.NOT_FOUND.getCode(), ResponseCode.NOT_FOUND.getDesc());
 * }
 * </pre>
 *
 * @author tongyin
 * @since 1.0.0
 * @see BaseEnum
 */
public enum ResponseCode implements BaseEnum<Integer> {

    /**
     * 操作成功。
     * <p>
     * 请求已成功处理，通常用于GET、PUT、PATCH请求的响应。
     * </p>
     */
    SUCCESS(200, "操作成功"),

    /**
     * 创建成功。
     * <p>
     * 资源创建成功，通常用于POST请求的响应。
     * </p>
     */
    CREATED(201, "创建成功"),

    /**
     * 无内容。
     * <p>
     * 请求成功但无返回内容，通常用于DELETE请求的响应。
     * </p>
     */
    NO_CONTENT(204, "无内容"),

    /**
     * 请求参数错误。
     * <p>
     * 客户端发送的请求参数不符合要求。
     * </p>
     */
    BAD_REQUEST(400, "请求参数错误"),

    /**
     * 未授权。
     * <p>
     * 客户端未提供有效的身份认证信息。
     * </p>
     */
    UNAUTHORIZED(401, "未授权"),

    /**
     * 禁止访问。
     * <p>
     * 客户端已认证，但没有访问该资源的权限。
     * </p>
     */
    FORBIDDEN(403, "禁止访问"),

    /**
     * 资源不存在。
     * <p>
     * 请求的资源在服务器上不存在。
     * </p>
     */
    NOT_FOUND(404, "资源不存在"),

    /**
     * 方法不允许。
     * <p>
     * 请求的HTTP方法不被服务器支持。
     * </p>
     */
    METHOD_NOT_ALLOWED(405, "方法不允许"),

    /**
     * 资源冲突。
     * <p>
     * 请求与服务器当前状态冲突，如唯一性约束冲突。
     * </p>
     */
    CONFLICT(409, "资源冲突"),

    /**
     * 服务器内部错误。
     * <p>
     * 服务器处理请求时发生未预期的错误。
     * </p>
     */
    INTERNAL_SERVER_ERROR(500, "服务器内部错误"),

    /**
     * 服务不可用。
     * <p>
     * 服务器暂时无法处理请求，通常由于过载或维护。
     * </p>
     */
    SERVICE_UNAVAILABLE(503, "服务不可用");

    /**
     * 状态码。
     */
    private final Integer code;

    /**
     * 状态描述。
     */
    private final String desc;

    /**
     * 构造方法。
     *
     * @param code 状态码
     * @param desc 状态描述
     */
    ResponseCode(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Integer getCode() {
        return this.code;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getDesc() {
        return this.desc;
    }
}