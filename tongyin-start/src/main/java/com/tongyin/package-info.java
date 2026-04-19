/**
 * 启动模块 - 应用程序入口点和资源配置。
 * <p>
 * 本模块是整个应用的启动入口，负责：
 * </p>
 *
 * <h2>主要职责</h2>
 * <ul>
 *     <li>启动Spring Boot应用</li>
 *     <li>聚合所有模块依赖</li>
 *     <li>管理配置文件</li>
 *     <li>管理数据库脚本</li>
 * </ul>
 *
 * <h2>资源文件</h2>
 *
 * <h3>配置文件</h3>
 * <ul>
 *     <li>application.yml - Spring Boot主配置文件</li>
 *     <li>包含数据库、Redis、MyBatis-Plus、JWT等配置</li>
 * </ul>
 *
 * <h3>数据库脚本</h3>
 * <ul>
 *     <li>db/schema.sql - 生产环境数据库结构</li>
 *     <li>db/schema_dev.sql - 开发环境数据库结构</li>
 *     <li>db/schema_sit.sql - 测试环境数据库结构</li>
 *     <li>db/init.sql - 初始化数据脚本</li>
 *     <li>db/README.md - 数据库脚本说明文档</li>
 * </ul>
 *
 * <h2>依赖关系</h2>
 * <pre>
 * tongyin-start
 *   ├── tongyin-common (公共模块)
 *   ├── tongyin-domain (领域层)
 *   ├── tongyin-application (应用层)
 *   ├── tongyin-infrastructure (基础设施层)
 *   └── tongyin-interface-rest (接口层)
 * </pre>
 *
 * <h2>启动类</h2>
 * <p>
 * {@link com.tongyin.TongyinApplication TongyinApplication} 是整个应用的启动入口，
 * 使用 {@code @SpringBootApplication} 注解自动配置Spring应用。
 * </p>
 *
 * <h2>运行方式</h2>
 *
 * <h3>开发环境</h3>
 * <pre>
 * mvn spring-boot:run -pl tongyin-start
 * </pre>
 *
 * <h3>生产环境</h3>
 * <pre>
 * # 构建可执行JAR
 * mvn clean package -DskipTests
 *
 * # 运行应用
 * java -jar tongyin-start/target/tongyin-start-1.0.0.jar
 * </pre>
 *
 * <h3>Docker部署（推荐）</h3>
 * <pre>
 * # 构建镜像
 * docker build -t tongyin-backend:1.0.0 .
 *
 * # 运行容器
 * docker run -d -p 8081:8081 tongyin-backend:1.0.0
 * </pre>
 *
 * @author tongyin
 * @since 1.0.0
 */
package com.tongyin;
