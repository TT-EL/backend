package com.tongyin.domain.user.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {

    @Nested
    @DisplayName("有效密码测试")
    class ValidPasswordTest {

        @Test
        @DisplayName("有效的密码应该创建成功")
        void shouldCreateValidPassword() {
            Password password = new Password("Abc12345");
            assertEquals("Abc12345", password.value());
        }

        @ParameterizedTest
        @ValueSource(strings = {"Abc12345", "Password123", "Test1234", "Abcdefg1"})
        @DisplayName("符合规则的密码应该创建成功")
        void shouldCreateValidPasswords(String passwordValue) {
            assertDoesNotThrow(() -> new Password(passwordValue));
        }
    }

    @Nested
    @DisplayName("无效密码测试")
    class InvalidPasswordTest {

        @Test
        @DisplayName("密码为null时应该抛出异常")
        void shouldThrowExceptionWhenNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password(null)
            );
            assertEquals("密码不能为空", exception.getMessage());
        }

        @Test
        @DisplayName("密码为空字符串时应该抛出异常")
        void shouldThrowExceptionWhenBlank() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password("")
            );
            assertEquals("密码不能为空", exception.getMessage());
        }

        @Test
        @DisplayName("密码长度小于8时应该抛出异常")
        void shouldThrowExceptionWhenTooShort() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password("Abc123")
            );
            assertEquals("密码长度必须在8-20个字符之间", exception.getMessage());
        }

        @Test
        @DisplayName("密码长度大于20时应该抛出异常")
        void shouldThrowExceptionWhenTooLong() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password("Abcdefghijklmnopqrst1")
            );
            assertEquals("密码长度必须在8-20个字符之间", exception.getMessage());
        }

        @Test
        @DisplayName("密码不包含大写字母时应该抛出异常")
        void shouldThrowExceptionWhenNoUppercase() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password("abcdefg1")
            );
            assertEquals("密码必须包含大小写字母和数字", exception.getMessage());
        }

        @Test
        @DisplayName("密码不包含小写字母时应该抛出异常")
        void shouldThrowExceptionWhenNoLowercase() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password("ABCDEFG1")
            );
            assertEquals("密码必须包含大小写字母和数字", exception.getMessage());
        }

        @Test
        @DisplayName("密码不包含数字时应该抛出异常")
        void shouldThrowExceptionWhenNoDigit() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Password("Abcdefgh")
            );
            assertEquals("密码必须包含大小写字母和数字", exception.getMessage());
        }
    }
}
