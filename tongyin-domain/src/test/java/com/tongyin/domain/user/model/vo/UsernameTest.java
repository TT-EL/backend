package com.tongyin.domain.user.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class UsernameTest {

    @Nested
    @DisplayName("有效用户名测试")
    class ValidUsernameTest {

        @Test
        @DisplayName("有效的用户名应该创建成功")
        void shouldCreateValidUsername() {
            Username username = new Username("testuser");
            assertEquals("testuser", username.value());
        }

        @ParameterizedTest
        @ValueSource(strings = {"abc", "testuser", "TestUser123", "user_name", "a1234567890123456789"})
        @DisplayName("符合规则的用户名应该创建成功")
        void shouldCreateValidUsernames(String usernameValue) {
            assertDoesNotThrow(() -> new Username(usernameValue));
        }
    }

    @Nested
    @DisplayName("无效用户名测试")
    class InvalidUsernameTest {

        @Test
        @DisplayName("用户名为null时应该抛出异常")
        void shouldThrowExceptionWhenNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Username(null)
            );
            assertEquals("用户名不能为空", exception.getMessage());
        }

        @Test
        @DisplayName("用户名为空字符串时应该抛出异常")
        void shouldThrowExceptionWhenBlank() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Username("")
            );
            assertEquals("用户名不能为空", exception.getMessage());
        }

        @Test
        @DisplayName("用户名长度小于3时应该抛出异常")
        void shouldThrowExceptionWhenTooShort() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Username("ab")
            );
            assertEquals("用户名长度必须在3-20个字符之间", exception.getMessage());
        }

        @Test
        @DisplayName("用户名长度大于20时应该抛出异常")
        void shouldThrowExceptionWhenTooLong() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Username("abcdefghijklmnopqrstu")
            );
            assertEquals("用户名长度必须在3-20个字符之间", exception.getMessage());
        }

        @Test
        @DisplayName("用户名不以字母开头时应该抛出异常")
        void shouldThrowExceptionWhenNotStartWithLetter() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Username("123user")
            );
            assertEquals("用户名必须以字母开头，只能包含字母、数字和下划线", exception.getMessage());
        }

        @Test
        @DisplayName("用户名包含特殊字符时应该抛出异常")
        void shouldThrowExceptionWhenContainsSpecialChars() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Username("test@user")
            );
            assertEquals("用户名必须以字母开头，只能包含字母、数字和下划线", exception.getMessage());
        }
    }
}
