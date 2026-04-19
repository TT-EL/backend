package com.tongyin.domain.user.model.vo;

import java.util.regex.Pattern;

/**
 * 邮箱值对象
 * <p>
 * 封装邮箱地址的业务校验规则，确保邮箱地址始终处于合法状态。
 * 邮箱必须符合标准邮箱格式。
 * </p>
 *
 * @param value 邮箱地址字符串
 */
public record Email(String value) {

    /** 邮箱正则：标准邮箱格式校验 */
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    /**
     * 邮箱构造校验
     * <p>
     * 在构造时自动执行以下校验：
     * <ol>
     *     <li>邮箱不能为空</li>
     *     <li>邮箱必须符合标准格式</li>
     * </ol>
     * </p>
     *
     * @throws IllegalArgumentException 邮箱不符合校验规则时抛出
     */
    public Email {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("邮箱不能为空");
        }
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("邮箱格式不正确");
        }
    }
}
