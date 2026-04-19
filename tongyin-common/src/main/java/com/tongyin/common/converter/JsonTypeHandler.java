package com.tongyin.common.converter;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedJdbcTypes;
import org.apache.ibatis.type.MappedTypes;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * JSON类型转换器。
 * <p>
 * 用于处理Java对象与数据库JSON/VARCHAR字段的转换。
 * 继承{@link BaseTypeHandler}，实现MyBatis的类型处理器接口。
 * 使用FastJSON2作为JSON序列化/反序列化工具。
 * </p>
 *
 * <h3>功能说明：</h3>
 * <ul>
 *     <li>将Java对象序列化为JSON字符串存入数据库VARCHAR字段</li>
 *     <li>将数据库VARCHAR字段中的JSON字符串反序列化为Java对象</li>
 *     <li>支持空值处理，避免NPE异常</li>
 *     <li>支持智能字段匹配（驼峰与下划线自动转换）</li>
 * </ul>
 *
 * <h3>使用场景：</h3>
 * <ul>
 *     <li>存储复杂对象结构（如配置信息、扩展属性）</li>
 *     <li>存储List、Map等集合类型</li>
 *     <li>存储需要灵活扩展的JSON数据</li>
 * </ul>
 *
 * <h3>使用示例：</h3>
 * <pre>
 * // 在实体类字段上标注
 * &#64;TableField(typeHandler = JsonTypeHandler.class)
 * private List&lt;String&gt; tags;
 *
 * // 或在MyBatis XML中指定
 * &lt;result column="config" property="config" typeHandler="com.tongyin.common.converter.JsonTypeHandler"/&gt;
 * </pre>
 *
 * <h3>注意事项：</h3>
 * <ul>
 *     <li>数据库字段类型应为VARCHAR、TEXT或JSON</li>
 *     <li>序列化时会保留null值（WriteMapNullValue特性）</li>
 *     <li>反序列化时支持智能字段匹配（SupportSmartMatch特性）</li>
 *     <li>类型参数不能为null，否则会抛出IllegalArgumentException</li>
 * </ul>
 *
 * @param <T> 要转换的Java对象类型
 * @author tongyin
 * @since 1.0.0
 */
@MappedTypes({Object.class})
@MappedJdbcTypes({JdbcType.VARCHAR})
public class JsonTypeHandler<T> extends BaseTypeHandler<T> {

    /**
     * 目标Java类型。
     * <p>
     * 用于反序列化时确定要转换的目标类型。
     * </p>
     */
    private final Class<T> type;

    /**
     * 构造方法。
     * <p>
     * MyBatis会通过反射调用此构造方法，
     * 传入{@code @MappedTypes}注解指定的类型。
     * </p>
     *
     * @param type 目标Java类型，不能为null
     * @throws IllegalArgumentException 当type为null时抛出
     */
    public JsonTypeHandler(Class<T> type) {
        if (type == null) {
            throw new IllegalArgumentException("Type argument cannot be null");
        }
        this.type = type;
    }

    /**
     * 设置非空参数。
     * <p>
     * 将Java对象序列化为JSON字符串，存入PreparedStatement。
     * 使用WriteMapNullValue特性，保留null值字段。
     * </p>
     *
     * @param ps PreparedStatement对象
     * @param i 参数索引位置
     * @param parameter 要设置的Java对象参数
     * @param jdbcType JDBC类型（通常忽略）
     * @throws SQLException SQL异常
     */
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, T parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, JSON.toJSONString(parameter, JSONWriter.Feature.WriteMapNullValue));
    }

    /**
     * 根据列名获取结果。
     * <p>
     * 从ResultSet中获取VARCHAR字段的JSON字符串，
     * 并反序列化为Java对象。
     * </p>
     *
     * @param rs ResultSet对象
     * @param columnName 列名
     * @return 反序列化后的Java对象，如果JSON为null或空则返回null
     * @throws SQLException SQL异常
     */
    @Override
    public T getNullableResult(ResultSet rs, String columnName) throws SQLException {
        String json = rs.getString(columnName);
        return parseJson(json);
    }

    /**
     * 根据列索引获取结果。
     * <p>
     * 从ResultSet中根据列索引位置获取VARCHAR字段的JSON字符串，
     * 并反序列化为Java对象。
     * </p>
     *
     * @param rs ResultSet对象
     * @param columnIndex 列索引位置（从1开始）
     * @return 反序列化后的Java对象，如果JSON为null或空则返回null
     * @throws SQLException SQL异常
     */
    @Override
    public T getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String json = rs.getString(columnIndex);
        return parseJson(json);
    }

    /**
     * 从CallableStatement获取结果。
     * <p>
     * 用于存储过程调用场景，从CallableStatement中获取结果。
     * </p>
     *
     * @param cs CallableStatement对象
     * @param columnIndex 列索引位置（从1开始）
     * @return 反序列化后的Java对象，如果JSON为null或空则返回null
     * @throws SQLException SQL异常
     */
    @Override
    public T getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String json = cs.getString(columnIndex);
        return parseJson(json);
    }

    /**
     * 解析JSON字符串。
     * <p>
     * 使用FastJSON2将JSON字符串反序列化为Java对象。
     * 启用SupportSmartMatch特性，支持字段名的智能匹配
     * （如驼峰命名与下划线命名的自动转换）。
     * </p>
     *
     * @param json JSON字符串
     * @return 反序列化后的Java对象，如果JSON为null或空则返回null
     */
    private T parseJson(String json) {
        if (json == null || json.isEmpty()) {
            return null;
        }
        return JSON.parseObject(json, type, JSONReader.Feature.SupportSmartMatch);
    }
}