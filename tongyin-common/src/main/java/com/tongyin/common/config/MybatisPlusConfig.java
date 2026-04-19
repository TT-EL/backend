package com.tongyin.common.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus配置类。
 * <p>
 * 配置MyBatis-Plus的核心功能，包括分页插件等。
 * 通过{@code @Configuration}注解标记为Spring配置类，
 * 配置的Bean会被Spring容器自动管理。
 * </p>
 *
 * <h3>配置的功能：</h3>
 * <ul>
 *     <li>分页插件：自动处理分页SQL生成，支持多种数据库方言</li>
 *     <li>后续可扩展：乐观锁插件、SQL性能分析插件等</li>
 * </ul>
 *
 * <h3>注意事项：</h3>
 * <ul>
 *     <li>分页插件需要在执行分页查询前配置</li>
 *     <li>DbType需要与实际数据库类型匹配</li>
 *     <li>单个拦截器的顺序不影响功能，多个拦截器时需要注意顺序</li>
 * </ul>
 *
 * @author tongyin
 * @since 1.0.0
 */
@Configuration
public class MybatisPlusConfig {

    /**
     * 创建MyBatis-Plus拦截器，配置分页插件。
     * <p>
     * 使用PostgreSQL数据库方言，自动处理分页查询的SQL生成。
     * 分页插件会拦截包含{@code IPage}参数的查询方法，
     * 自动添加LIMIT和OFFSET语句。
     * </p>
     *
     * <h3>使用示例：</h3>
     * <pre>
     * // 在Mapper中使用分页
     * Page&lt;User&gt; page = new Page&lt;&gt;(1, 10);
     * userMapper.selectPage(page, null);
     * // 返回的分页对象包含总记录数、当前页数据等信息
     * </pre>
     *
     * @return 配置好分页插件的MyBatis-Plus拦截器实例
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.POSTGRE_SQL));
        return interceptor;
    }
}