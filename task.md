### 数据库建模

### 后端

现在我需要构建一个Springboot后段项目，项目名称为tongyin，项目版本为1.0.0，需要使用的技术栈包括：
- Springboot version >= 3.2.0
- JDK version >= 21
- postgresql
- Redis
- Mybatis-Plus
- Mybatis 拦截器，实现delete_flag的自动填充
- Lombok
- Swagger-2
- MapperStruct
- Maven
- SpringSecurity + jwt + redis
- FastJson2
先使用这些框架搭建一个可以正常运行的项目，项目需要使用DDD，可以先构建一下对人员的管理模块，包括人员的注册、登录、信息查询、信息修改等功能。需要使用DDD的架构模式，将项目分为多个模块，每个模块都有自己的职责和接口，实现高内聚低耦合
对domain层的方法需要生成对应的测试方法，测试方法需要覆盖所有方法的正确性，包括边界条件和异常情况
