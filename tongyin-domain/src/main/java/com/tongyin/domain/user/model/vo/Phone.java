package com.tongyin.domain.user.model.vo;

import java.util.regex.Pattern;

/**
 * 手机号值对象
 * <p>
 * 封装中国大陆手机号的业务校验规则，确保手机号始终处于合法状态。
 * 手机号必须符合中国大陆手机号格式：以1开头，第二位为3-9，共11位数字。
 * </p>
 *
 * @param value 手机号码字符串
 */
public record Phone(String value) {

    /** 中国大陆手机号正则：以1开头，第二位3-9，共11位数字 */
    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    /**
     * 手机号构造校验
     * <p>
     * 在构造时自动执行以下校验：
     * <ol>
     *     <li>手机号不能为空</li>
     *     <li>手机号必须符合中国大陆手机号格式</li>
     * </ol>
     * </p>
     *
     * @throws IllegalArgumentException 手机号不符合校验规则时抛出
     */
    public Phone {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("手机号不能为空");
        }
        if (!PHONE_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("手机号格式不正确");
        }
    }
}
