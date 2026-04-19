package com.tongyin.common.pool;

/**
 * 字符串常量池接口。
 * <p>
 * 使用接口定义字符串常量，接口中的字段默认为public static final。
 * 提供常用字符串常量的集中管理，避免代码中出现魔法字符串。
 * </p>
 *
 * <h3>主要分类：</h3>
 * <ul>
 *     <li>基础字符：空格、逗号、冒号、点号等</li>
 *     <li>括号类：圆括号、方括号、花括号</li>
 *     <li>HTTP相关：请求方法、内容类型（通过{@link Http}子接口）</li>
 *     <li>缓存相关：缓存键前缀（通过{@link Cache}子接口）</li>
 *     <li>时间相关：日期时间格式（通过{@link Time}子接口）</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>
 * String filename = "report" + StringPool.DOT + "pdf";
 * String cacheKey = StringPool.Cache.USER_CACHE_PREFIX + userId;
 * String formattedDate = dateString.replace(StringPool.DASH, StringPool.EMPTY);
 * </pre>
 *
 * @author tongyin
 * @since 1.0.0
 */
public interface StringPool {

    /**
     * 空字符串。
     */
    String EMPTY = "";

    /**
     * 空格字符。
     */
    String SPACE = " ";

    /**
     * 点号。
     */
    String DOT = ".";

    /**
     * 逗号。
     */
    String COMMA = ",";

    /**
     * 分号。
     */
    String SEMICOLON = ";";

    /**
     * 冒号。
     */
    String COLON = ":";

    /**
     * 下划线。
     */
    String UNDERSCORE = "_";

    /**
     * 连字符/减号。
     */
    String DASH = "-";

    /**
     * 斜杠。
     */
    String SLASH = "/";

    /**
     * 反斜杠。
     */
    String BACKSLASH = "\\";

    /**
     * 垂直线/管道符。
     */
    String VERTICAL_BAR = "|";

    /**
     * @符号。
     */
    String AT = "@";

    /**
     * 井号。
     */
    String HASH = "#";

    /**
     * 美元符号。
     */
    String DOLLAR = "$";

    /**
     * 百分号。
     */
    String PERCENT = "%";

    /**
     * 插入符/脱字符。
     */
    String CARET = "^";

    /**
     * &符号。
     */
    String AMPERSAND = "&";

    /**
     * 星号。
     */
    String ASTERISK = "*";

    /**
     * 加号。
     */
    String PLUS = "+";

    /**
     * 等号。
     */
    String EQUALS = "=";

    /**
     * 感叹号。
     */
    String EXCLAMATION_MARK = "!";

    /**
     * 问号。
     */
    String QUESTION_MARK = "?";

    /**
     * 单引号。
     */
    String SINGLE_QUOTE = "'";

    /**
     * 双引号。
     */
    String DOUBLE_QUOTE = "\"";

    /**
     * 左圆括号。
     */
    String LEFT_PARENTHESIS = "(";

    /**
     * 右圆括号。
     */
    String RIGHT_PARENTHESIS = ")";

    /**
     * 左方括号。
     */
    String LEFT_BRACKET = "[";

    /**
     * 右方括号。
     */
    String RIGHT_BRACKET = "]";

    /**
     * 左花括号。
     */
    String LEFT_BRACE = "{";

    /**
     * 右花括号。
     */
    String RIGHT_BRACE = "}";

    /**
     * 小于号。
     */
    String LESS_THAN = "<";

    /**
     * 大于号。
     */
    String GREATER_THAN = ">";

    /**
     * 换行符。
     */
    String NEWLINE = "\n";

    /**
     * 制表符。
     */
    String TAB = "\t";

    /**
     * 回车符。
     */
    String CARRIAGE_RETURN = "\r";

    /**
     * HTTP相关字符串常量。
     * <p>
     * 提供HTTP请求方法、请求头、内容类型等常量定义。
     * </p>
     */
    interface Http {

        /**
         * GET请求方法。
         */
        String GET = "GET";

        /**
         * POST请求方法。
         */
        String POST = "POST";

        /**
         * PUT请求方法。
         */
        String PUT = "PUT";

        /**
         * DELETE请求方法。
         */
        String DELETE = "DELETE";

        /**
         * PATCH请求方法。
         */
        String PATCH = "PATCH";

        /**
         * HEAD请求方法。
         */
        String HEAD = "HEAD";

        /**
         * OPTIONS请求方法。
         */
        String OPTIONS = "OPTIONS";

        /**
         * TRACE请求方法。
         */
        String TRACE = "TRACE";

        /**
         * Content-Type请求头名称。
         */
        String CONTENT_TYPE = "Content-Type";

        /**
         * JSON内容类型。
         */
        String APPLICATION_JSON = "application/json";

        /**
         * XML内容类型。
         */
        String APPLICATION_XML = "application/xml";

        /**
         * HTML内容类型。
         */
        String TEXT_HTML = "text/html";

        /**
         * 纯文本内容类型。
         */
        String TEXT_PLAIN = "text/plain";

        /**
         * 表单URL编码内容类型。
         */
        String FORM_URLENCODED = "application/x-www-form-urlencoded";

        /**
         * 多部分表单数据内容类型，用于文件上传。
         */
        String MULTIPART_FORM_DATA = "multipart/form-data";
    }

    /**
     * 缓存相关字符串常量。
     * <p>
     * 提供Redis缓存键前缀等常量定义，用于统一管理缓存命名空间。
     * </p>
     */
    interface Cache {

        /**
         * 缓存基础前缀。
         */
        String CACHE_PREFIX = "tongyin:";

        /**
         * 用户缓存键前缀。
         */
        String USER_CACHE_PREFIX = "tongyin:user:";

        /**
         * 令牌缓存键前缀。
         */
        String TOKEN_CACHE_PREFIX = "tongyin:token:";

        /**
         * 分布式锁键前缀。
         */
        String LOCK_PREFIX = "tongyin:lock:";
    }

    /**
     * 时间格式相关字符串常量。
     * <p>
     * 提供日期、时间、时间戳等格式化模板。
     * </p>
     */
    interface Time {

        /**
         * 日期格式：年-月-日。
         */
        String DATE_FORMAT = "yyyy-MM-dd";

        /**
         * 时间格式：时:分:秒。
         */
        String TIME_FORMAT = "HH:mm:ss";

        /**
         * 日期时间格式：年-月-日 时:分:秒。
         */
        String DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

        /**
         * 时间戳格式：年月日时分秒（无分隔符）。
         */
        String TIMESTAMP_FORMAT = "yyyyMMddHHmmss";

        /**
         * ISO日期时间格式。
         */
        String ISO_DATETIME_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
    }
}