package com.tongyin.domain.user.model.vo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PhoneTest {

    @Nested
    @DisplayName("有效手机号测试")
    class ValidPhoneTest {

        @Test
        @DisplayName("有效的手机号应该创建成功")
        void shouldCreateValidPhone() {
            Phone phone = new Phone("13800138000");
            assertEquals("13800138000", phone.value());
        }

        @ParameterizedTest
        @ValueSource(strings = {"13800138000", "15012345678", "18600001111", "19900001111"})
        @DisplayName("符合规则的手机号应该创建成功")
        void shouldCreateValidPhones(String phoneValue) {
            assertDoesNotThrow(() -> new Phone(phoneValue));
        }
    }

    @Nested
    @DisplayName("无效手机号测试")
    class InvalidPhoneTest {

        @Test
        @DisplayName("手机号为null时应该抛出异常")
        void shouldThrowExceptionWhenNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Phone(null)
            );
            assertEquals("手机号不能为空", exception.getMessage());
        }

        @Test
        @DisplayName("手机号为空字符串时应该抛出异常")
        void shouldThrowExceptionWhenBlank() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Phone("")
            );
            assertEquals("手机号不能为空", exception.getMessage());
        }

        @ParameterizedTest
        @ValueSource(strings = {"12800138000", "23800138000", "1380013800", "138001380001", "abcdefghijk"})
        @DisplayName("格式不正确的手机号应该抛出异常")
        void shouldThrowExceptionWhenInvalidFormat(String phoneValue) {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> new Phone(phoneValue)
            );
        }
    }
}
