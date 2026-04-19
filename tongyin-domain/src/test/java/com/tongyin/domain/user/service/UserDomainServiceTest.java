package com.tongyin.domain.user.service;

import com.tongyin.domain.user.model.User;
import com.tongyin.domain.user.model.UserStatus;
import com.tongyin.domain.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserDomainServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserDomainService.PasswordEncoder passwordEncoder;

    private UserDomainService userDomainService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        userDomainService = new UserDomainService(userRepository);
    }

    @Nested
    @DisplayName("register 方法测试")
    class RegisterTest {

        @Test
        @DisplayName("正常注册用户")
        void shouldRegisterUserSuccessfully() {
            when(userRepository.existsByUsername("testuser")).thenReturn(false);
            when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
            when(userRepository.existsByPhone("13800138000")).thenReturn(false);
            when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
                User user = invocation.getArgument(0);
                user.setId(1L);
                return user;
            });

            User user = userDomainService.register("testuser", "encodedPassword", "test@example.com", "13800138000", "Test User");

            assertNotNull(user);
            assertEquals("testuser", user.getUsername());
            assertEquals("encodedPassword", user.getPassword());
            assertEquals("test@example.com", user.getEmail());
            assertEquals("13800138000", user.getPhone());
            assertEquals("Test User", user.getNickname());
            assertEquals(UserStatus.ACTIVE, user.getStatus());
            assertFalse(user.getDeleted());
            verify(userRepository).save(any(User.class));
        }

        @Test
        @DisplayName("用户名已存在时抛出异常")
        void shouldThrowExceptionWhenUsernameExists() {
            when(userRepository.existsByUsername("testuser")).thenReturn(true);

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.register("testuser", "encodedPassword", null, null, null)
            );

            assertEquals("用户名已存在", exception.getMessage());
            verify(userRepository, never()).save(any());
        }

        @Test
        @DisplayName("邮箱已被注册时抛出异常")
        void shouldThrowExceptionWhenEmailExists() {
            when(userRepository.existsByUsername("testuser")).thenReturn(false);
            when(userRepository.existsByEmail("test@example.com")).thenReturn(true);

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.register("testuser", "encodedPassword", "test@example.com", null, null)
            );

            assertEquals("邮箱已被注册", exception.getMessage());
            verify(userRepository, never()).save(any());
        }

        @Test
        @DisplayName("手机号已被注册时抛出异常")
        void shouldThrowExceptionWhenPhoneExists() {
            when(userRepository.existsByUsername("testuser")).thenReturn(false);
            when(userRepository.existsByEmail("test@example.com")).thenReturn(false);
            when(userRepository.existsByPhone("13800138000")).thenReturn(true);

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.register("testuser", "encodedPassword", "test@example.com", "13800138000", null)
            );

            assertEquals("手机号已被注册", exception.getMessage());
            verify(userRepository, never()).save(any());
        }

        @Test
        @DisplayName("昵称为null时使用用户名作为昵称")
        void shouldUseUsernameAsNicknameWhenNicknameIsNull() {
            when(userRepository.existsByUsername("testuser")).thenReturn(false);
            when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

            User user = userDomainService.register("testuser", "encodedPassword", null, null, null);

            assertEquals("testuser", user.getNickname());
        }
    }

    @Nested
    @DisplayName("login 方法测试")
    class LoginTest {

        @Test
        @DisplayName("正常登录")
        void shouldLoginSuccessfully() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .password("encodedPassword")
                    .status(UserStatus.ACTIVE)
                    .deleted(false)
                    .build();

            when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
            when(passwordEncoder.matches("rawPassword", "encodedPassword")).thenReturn(true);

            User user = userDomainService.login("testuser", "rawPassword", passwordEncoder);

            assertNotNull(user);
            assertEquals("testuser", user.getUsername());
        }

        @Test
        @DisplayName("用户不存在时抛出异常")
        void shouldThrowExceptionWhenUserNotFound() {
            when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.login("testuser", "rawPassword", passwordEncoder)
            );

            assertEquals("用户名或密码错误", exception.getMessage());
        }

        @Test
        @DisplayName("密码错误时抛出异常")
        void shouldThrowExceptionWhenPasswordWrong() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .password("encodedPassword")
                    .status(UserStatus.ACTIVE)
                    .deleted(false)
                    .build();

            when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));
            when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.login("testuser", "wrongPassword", passwordEncoder)
            );

            assertEquals("用户名或密码错误", exception.getMessage());
        }

        @Test
        @DisplayName("用户被禁用时抛出异常")
        void shouldThrowExceptionWhenUserInactive() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .password("encodedPassword")
                    .status(UserStatus.INACTIVE)
                    .deleted(false)
                    .build();

            when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.login("testuser", "rawPassword", passwordEncoder)
            );

            assertEquals("用户已被禁用或删除", exception.getMessage());
        }

        @Test
        @DisplayName("用户被删除时抛出异常")
        void shouldThrowExceptionWhenUserDeleted() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .password("encodedPassword")
                    .status(UserStatus.ACTIVE)
                    .deleted(true)
                    .build();

            when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(mockUser));

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.login("testuser", "rawPassword", passwordEncoder)
            );

            assertEquals("用户已被禁用或删除", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("getUserInfo 方法测试")
    class GetUserInfoTest {

        @Test
        @DisplayName("正常获取用户信息")
        void shouldGetUserInfoSuccessfully() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .build();

            when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));

            User user = userDomainService.getUserInfo(1L);

            assertNotNull(user);
            assertEquals("testuser", user.getUsername());
        }

        @Test
        @DisplayName("用户不存在时抛出异常")
        void shouldThrowExceptionWhenUserNotFound() {
            when(userRepository.findById(1L)).thenReturn(Optional.empty());

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.getUserInfo(1L)
            );

            assertEquals("用户不存在", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("updateUserInfo 方法测试")
    class UpdateUserInfoTest {

        @Test
        @DisplayName("正常更新用户信息")
        void shouldUpdateUserInfoSuccessfully() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .status(UserStatus.ACTIVE)
                    .deleted(false)
                    .build();

            when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
            when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

            User user = userDomainService.updateUserInfo(1L, "New Nickname", "new-avatar-url");

            assertEquals("New Nickname", user.getNickname());
            assertEquals("new-avatar-url", user.getAvatar());
        }

        @Test
        @DisplayName("用户不存在时抛出异常")
        void shouldThrowExceptionWhenUserNotFound() {
            when(userRepository.findById(1L)).thenReturn(Optional.empty());

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.updateUserInfo(1L, "New Nickname", "new-avatar-url")
            );

            assertEquals("用户不存在", exception.getMessage());
        }

        @Test
        @DisplayName("用户被禁用时抛出异常")
        void shouldThrowExceptionWhenUserInactive() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .status(UserStatus.INACTIVE)
                    .deleted(false)
                    .build();

            when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.updateUserInfo(1L, "New Nickname", "new-avatar-url")
            );

            assertEquals("用户已被禁用或删除", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("changePassword 方法测试")
    class ChangePasswordTest {

        @Test
        @DisplayName("正常修改密码")
        void shouldChangePasswordSuccessfully() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .password("oldEncodedPassword")
                    .build();

            when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
            when(passwordEncoder.matches("oldPassword", "oldEncodedPassword")).thenReturn(true);
            when(passwordEncoder.encode("newPassword")).thenReturn("newEncodedPassword");
            when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

            assertDoesNotThrow(() -> userDomainService.changePassword(1L, "oldPassword", "newPassword", passwordEncoder));
            verify(userRepository).save(any(User.class));
        }

        @Test
        @DisplayName("原密码错误时抛出异常")
        void shouldThrowExceptionWhenOldPasswordWrong() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .password("oldEncodedPassword")
                    .build();

            when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
            when(passwordEncoder.matches("wrongPassword", "oldEncodedPassword")).thenReturn(false);

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.changePassword(1L, "wrongPassword", "newPassword", passwordEncoder)
            );

            assertEquals("原密码错误", exception.getMessage());
            verify(userRepository, never()).save(any());
        }
    }

    @Nested
    @DisplayName("deactivateUser 方法测试")
    class DeactivateUserTest {

        @Test
        @DisplayName("正常停用用户")
        void shouldDeactivateUserSuccessfully() {
            User mockUser = User.builder()
                    .id(1L)
                    .username("testuser")
                    .status(UserStatus.ACTIVE)
                    .build();

            when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
            when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

            assertDoesNotThrow(() -> userDomainService.deactivateUser(1L));
            verify(userRepository).save(any(User.class));
        }

        @Test
        @DisplayName("用户不存在时抛出异常")
        void shouldThrowExceptionWhenUserNotFound() {
            when(userRepository.findById(1L)).thenReturn(Optional.empty());

            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> userDomainService.deactivateUser(1L)
            );

            assertEquals("用户不存在", exception.getMessage());
        }
    }
}
