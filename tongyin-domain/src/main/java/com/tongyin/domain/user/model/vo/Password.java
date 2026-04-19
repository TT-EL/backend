package com.tongyin.domain.user.model.vo;

import java.util.regex.Pattern;

/**
 * 密码值对象
 * <p>
 * 封装密码强度的业务校验规则，确保密码始终满足安全要求。
 * 密码长度必须为8-20个字符，且必须同时包含大写字母、小写字母和数字。
 * </p>
 *
 * @param value 密码字符串
 */
public record Password(String value) {

    /** 密码正则：必须包含大小写字母和数字，长度8-20 */
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{8,20}$");

    /**
     * 密码构造校验
     * <p>
     * 在构造时自动执行以下校验：
     * <ol>
     *     <li>密码不能为空</li>
     *     <li>密码长度必须在8-20个字符之间</li>
     *     <li>密码必须同时包含大写字母、小写字母和数字</li>
     * </ol>
     * </p>
     *
     * @throws IllegalArgumentException 密码不符合校验规则时抛出
     */
    public Password {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("密码不能为空");
        }
        if (value.length() < 8 || value.length() > 20) {
            throw new IllegalArgumentException("密码长度必须在8-20个字符之间");
        }
        if (!PASSWORD_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("密码必须包含大小写字母和数字");
        }
    }
}
