package com.tongyin.infrastructure.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import org.apache.ibatis.reflection.MetaObject;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * MyBatis-Plus自动填充处理器。
 * <p>
 * 实现MyBatis-Plus的{@link MetaObjectHandler}接口，在执行插入和更新操作时
 * 自动填充公共字段，包括创建时间（createdAt）、更新时间（updatedAt）和逻辑删除标识（deleted）。
 * </p>
 *
 * @author tongyin
 */
@Component
public class MybatisMetaObjectHandler implements MetaObjectHandler {

    /**
     * 插入操作时自动填充字段。
     * <p>
     * 填充创建时间为当前时间、更新时间为当前时间、逻辑删除标识为false。
     * </p>
     *
     * @param metaObject MyBatis元对象，用于操作实体字段
     */
    @Override
    public void insertFill(MetaObject metaObject) {
        this.strictInsertFill(metaObject, "createdAt", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "updatedAt", LocalDateTime.class, LocalDateTime.now());
        this.strictInsertFill(metaObject, "deleted", Boolean.class, false);
    }

    /**
     * 更新操作时自动填充字段。
     * <p>
     * 填充更新时间为当前时间。
     * </p>
     *
     * @param metaObject MyBatis元对象，用于操作实体字段
     */
    @Override
    public void updateFill(MetaObject metaObject) {
        this.strictUpdateFill(metaObject, "updatedAt", LocalDateTime.class, LocalDateTime.now());
    }
}
