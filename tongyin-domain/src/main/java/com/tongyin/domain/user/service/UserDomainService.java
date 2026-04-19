package com.tongyin.domain.user.service;

import com.tongyin.domain.user.model.User;
import com.tongyin.domain.user.model.UserStatus;
import com.tongyin.domain.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 用户领域服务
 * <p>
 * 封装用户相关的核心业务规则和领域逻辑。
 * 在DDD中负责协调聚合根与仓储之间的交互，处理跨聚合的业务流程。
 * 包括用户注册、登录验证、信息管理、密码变更等核心领域操作。
 * </p>
 */
@Service
public class UserDomainService {

    /** 用户仓储，用于用户数据的持久化操作 */
    private final UserRepository userRepository;

    /**
     * 构造用户领域服务
     *
     * @param userRepository 用户仓储实例
     */
    public UserDomainService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * 注册新用户
     * <p>
     * 执行用户唯一性校验（用户名、邮箱、手机号），校验通过后创建用户并持久化。
     * 新注册用户默认状态为ACTIVE。
     * </p>
     *
     * @param username       用户名
     * @param encodedPassword 已编码的密码
     * @param email          邮箱地址，可为空
     * @param phone          手机号码，可为空
     * @param nickname       昵称，为空时使用用户名作为昵称
     * @return 注册成功的用户领域模型
     * @throws IllegalArgumentException 用户名、邮箱或手机号已存在时抛出
     */
    public User register(String username, String encodedPassword, String email, String phone, String nickname) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("用户名已存在");
        }
        if (email != null && !email.isBlank() && userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("邮箱已被注册");
        }
        if (phone != null && !phone.isBlank() && userRepository.existsByPhone(phone)) {
            throw new IllegalArgumentException("手机号已被注册");
        }

        User user = User.builder()
                .username(username)
                .password(encodedPassword)
                .email(email)
                .phone(phone)
                .nickname(nickname != null ? nickname : username)
                .status(UserStatus.ACTIVE)
                .createDateTime(LocalDateTime.now())
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag(User.DELETED_NO)
                .build();

        return userRepository.save(user);
    }

    /**
     * 用户登录验证
     * <p>
     * 根据用户名查找用户，校验用户状态和密码是否匹配。
     * </p>
     *
     * @param username        用户名
     * @param rawPassword     原始密码（未编码）
     * @param passwordEncoder 密码编码器，用于密码匹配验证
     * @return 登录成功的用户领域模型
     * @throws IllegalArgumentException 用户名不存在、用户已禁用或密码错误时抛出
     */
    public User login(String username, String rawPassword, PasswordEncoder passwordEncoder) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("用户名或密码错误"));

        if (!user.isActive()) {
            throw new IllegalArgumentException("用户已被禁用或删除");
        }

        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new IllegalArgumentException("用户名或密码错误");
        }

        return user;
    }

    /**
     * 获取用户信息
     *
     * @param userId 用户ID
     * @return 用户领域模型
     * @throws IllegalArgumentException 用户不存在时抛出
     */
    public User getUserInfo(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
    }

    /**
     * 更新用户资料
     * <p>
     * 更新用户的昵称和头像信息，仅激活状态的用户允许更新。
     * </p>
     *
     * @param userId   用户ID
     * @param nickname 新昵称，可为空
     * @param avatar   新头像URL，可为空
     * @return 更新后的用户领域模型
     * @throws IllegalArgumentException 用户不存在或已禁用时抛出
     */
    public User updateUserInfo(Long userId, String nickname, String avatar) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));

        if (!user.isActive()) {
            throw new IllegalArgumentException("用户已被禁用或删除");
        }

        user.updateProfile(nickname, avatar);
        return userRepository.save(user);
    }

    /**
     * 修改用户密码
     * <p>
     * 验证原密码正确后，将密码更新为新密码（编码后）。
     * </p>
     *
     * @param userId          用户ID
     * @param oldPassword     原始密码（未编码）
     * @param newPassword     新密码（未编码）
     * @param passwordEncoder 密码编码器，用于密码验证和编码
     * @throws IllegalArgumentException 用户不存在或原密码错误时抛出
     */
    public void changePassword(Long userId, String oldPassword, String newPassword, PasswordEncoder passwordEncoder) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));

        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new IllegalArgumentException("原密码错误");
        }

        user.changePassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    /**
     * 停用用户
     * <p>
     * 将用户状态设置为INACTIVE，停用后用户将无法登录。
     * </p>
     *
     * @param userId 用户ID
     * @throws IllegalArgumentException 用户不存在时抛出
     */
    public void deactivateUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("用户不存在"));
        user.deactivate();
        userRepository.save(user);
    }

    /**
     * 密码编码器接口
     * <p>
     * 领域层定义的密码编码器端口，由基础设施层提供具体实现。
     * 采用端口-适配器模式，使领域层不依赖具体的加密技术。
     * </p>
     */
    public interface PasswordEncoder {

        /**
         * 对原始密码进行编码
         *
         * @param rawPassword 原始密码
         * @return 编码后的密码字符串
         */
        String encode(CharSequence rawPassword);

        /**
         * 验证原始密码与编码密码是否匹配
         *
         * @param rawPassword     原始密码
         * @param encodedPassword 编码后的密码
         * @return 匹配返回true，不匹配返回false
         */
        boolean matches(CharSequence rawPassword, String encodedPassword);
    }
}
