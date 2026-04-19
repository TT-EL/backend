package com.tongyin.domain.user.repository;

import com.tongyin.domain.user.model.User;

import java.util.Optional;

/**
 * 用户仓储接口
 * <p>
 * 定义用户聚合根的持久化领域契约，属于DDD中的Repository模式。
 * 隔离领域层与基础设施层，提供面向领域模型的用户数据访问抽象。
 * </p>
 */
public interface UserRepository {

    /**
     * 保存用户
     * <p>
     * 新用户执行插入操作，已有用户执行更新操作。
     * </p>
     *
     * @param user 待保存的用户领域模型
     * @return 保存后的用户领域模型（含生成的ID）
     */
    User save(User user);

    /**
     * 根据用户ID查找用户
     *
     * @param id 用户ID
     * @return 用户领域模型，不存在则返回空的Optional
     */
    Optional<User> findById(Long id);

    /**
     * 根据用户名查找用户
     *
     * @param username 用户名
     * @return 用户领域模型，不存在则返回空的Optional
     */
    Optional<User> findByUsername(String username);

    /**
     * 根据邮箱查找用户
     *
     * @param email 邮箱地址
     * @return 用户领域模型，不存在则返回空的Optional
     */
    Optional<User> findByEmail(String email);

    /**
     * 根据手机号查找用户
     *
     * @param phone 手机号码
     * @return 用户领域模型，不存在则返回空的Optional
     */
    Optional<User> findByPhone(String phone);

    /**
     * 判断用户名是否已存在
     *
     * @param username 用户名
     * @return 用户名已存在返回true，否则返回false
     */
    boolean existsByUsername(String username);

    /**
     * 判断邮箱是否已被注册
     *
     * @param email 邮箱地址
     * @return 邮箱已被注册返回true，否则返回false
     */
    boolean existsByEmail(String email);

    /**
     * 判断手机号是否已被注册
     *
     * @param phone 手机号码
     * @return 手机号已被注册返回true，否则返回false
     */
    boolean existsByPhone(String phone);

    /**
     * 根据用户ID删除用户
     * <p>
     * 具体删除策略（物理删除或软删除）由实现层决定。
     * </p>
     *
     * @param id 用户ID
     */
    void deleteById(Long id);
}
