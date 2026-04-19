package com.tongyin.common;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器。
 * <p>
 * 使用{@code @RestControllerAdvice}注解，统一处理Controller层抛出的异常，
 * 将异常转换为统一的响应格式{@link Result}。
 * </p>
 *
 * <h3>处理的异常类型：</h3>
 * <ul>
 *     <li>{@link IllegalArgumentException} - 非法参数异常，返回400错误</li>
 *     <li>{@link MethodArgumentNotValidException} - 参数验证失败异常，返回400错误</li>
 *     <li>{@link Exception} - 其他未捕获异常，返回500错误</li>
 * </ul>
 *
 * <h3>响应格式：</h3>
 * <pre>
 * {
 *   "code": 400,
 *   "message": "具体错误信息",
 *   "data": null
 * }
 * </pre>
 *
 * @author tongyin
 * @since 1.0.0
 * @see Result
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理非法参数异常。
     * <p>
     * 当业务逻辑中抛出{@link IllegalArgumentException}时，
     * 将异常消息返回给客户端，HTTP状态码为400。
     * </p>
     *
     * <h3>使用场景：</h3>
     * <ul>
     *     <li>参数值不在允许范围内</li>
     *     <li>业务规则校验失败</li>
     *     <li>状态转换不合法</li>
     * </ul>
     *
     * @param e 非法参数异常
     * @return 包含错误信息的响应实体
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Result<Void>> handleIllegalArgumentException(IllegalArgumentException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Result.error(400, e.getMessage()));
    }

    /**
     * 处理参数验证失败异常。
     * <p>
     * 当使用{@code @Valid}注解进行参数校验失败时，
     * Spring会抛出{@link MethodArgumentNotValidException}。
     * 该方法会提取所有字段错误信息。
     * </p>
     *
     * <h3>使用场景：</h3>
     * <ul>
     *     <li>请求参数不满足@NotBlank、@NotNull等注解约束</li>
     *     <li>请求体JSON字段不满足验证规则</li>
     * </ul>
     *
     * @param ex 参数验证失败异常
     * @return 包含错误信息的响应实体
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<Map<String, String>>> handleValidationExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Result.error(400, "参数验证失败"));
    }

    /**
     * 处理其他未捕获异常。
     * <p>
     * 作为兜底处理器，捕获所有未被其他处理器处理的异常。
     * 为避免敏感信息泄露，统一返回"服务器内部错误"消息。
     * </p>
     *
     * <h3>注意事项：</h3>
     * <ul>
     *     <li>生产环境不应返回详细的异常堆栈信息</li>
     *     <li>建议配合日志记录异常详情</li>
     *     <li>可以根据需要添加更多特定的异常处理器</li>
     * </ul>
     *
     * @param e 异常
     * @return 包含通用错误信息的响应实体
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleException(Exception e) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Result.error("服务器内部错误"));
    }
}