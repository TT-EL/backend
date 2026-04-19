package com.tongyin.domain.user.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {

    @Nested
    @DisplayName("有效邮箱测试")
    class ValidEmailTest {

        @Test
        @DisplayName("有效的邮箱应该创建成功")
        void shouldCreateValidEmail() {
            Email email = new Email("test@example.com");
            assertEquals("test@example.com", email.value());
        }

        @ParameterizedTest
        @ValueSource(strings = {"test@example.com", "user.name@domain.org", "test123@test.co.uk"})
        @DisplayName("符合规则的邮箱应该创建成功")
        void shouldCreateValidEmails(String emailValue) {
            assertDoesNotThrow(() -> new Email(emailValue));
        }
    }

    @Nested
    @DisplayName("无效邮箱测试")
    class InvalidEmailTest {

        @Test
        @DisplayName("邮箱为null时应该抛出异常")
        void shouldThrowExceptionWhenNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Email(null)
            );
            assertEquals("邮箱不能为空", exception.getMessage());
        }

        @Test
        @DisplayName("邮箱为空字符串时应该抛出异常")
        void shouldThrowExceptionWhenBlank() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Email("")
            );
            assertEquals("邮箱不能为空", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"invalid", "invalid@", "@domain.com", "test@.com", "test@domain"})
        @DisplayName("格式不正确的邮箱应该抛出异常")
        void shouldThrowExceptionWhenInvalidFormat(String emailValue) {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Email(emailValue)
            );
        }
    }
}
