package com.tongyin.domain.user.model.vo;

import java.util.regex.Pattern;

/**
 * 用户名值对象
 * <p>
 * 封装用户名的业务校验规则，确保用户名始终处于合法状态。
 * 用户名必须以字母开头，长度为3-20个字符，只能包含字母、数字和下划线。
 * </p>
 *
 * @param value 用户名字符串
 */
public record Username(String value) {

    /** 用户名正则：以字母开头，仅含字母、数字、下划线，长度3-20 */
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z][a-zA-Z0-9_]{2,19}$");

    /**
     * 用户名构造校验
     * <p>
     * 在构造时自动执行以下校验：
     * <ol>
     *     <li>用户名不能为空</li>
     *     <li>用户名长度必须在3-20个字符之间</li>
     *     <li>用户名必须以字母开头，只能包含字母、数字和下划线</li>
     * </ol>
     * </p>
     *
     * @throws IllegalArgumentException 用户名不符合校验规则时抛出
     */
    public Username {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (value.length() < 3 || value.length() > 20) {
            throw new IllegalArgumentException("用户名长度必须在3-20个字符之间");
        }
        if (!USERNAME_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("用户名必须以字母开头，只能包含字母、数字和下划线");
        }
    }
}
