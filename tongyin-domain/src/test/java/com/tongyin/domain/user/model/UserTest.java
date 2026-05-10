package com.tongyin.domain.user.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private User createTestUser() {
        return User.builder()
                .id(1L)
                .username("testuser")
                .password("encodedPassword")
                .email("test@example.com")
                .phone("13800138000")
                .nickname("Test User")
                .status(UserStatus.ACTIVE)
                .createDateTime(LocalDateTime.now())
                .lastUpdateDateTime(LocalDateTime.now())
                .deleteFlag("N")
                .build();
    }

    @Nested
    @DisplayName("isActive 方法测试")
    class IsActiveTest {

        @Test
        @DisplayName("当状态为ACTIVE且未删除时，返回true")
        void shouldReturnTrueWhenActiveAndNotDeleted() {
            User user = createTestUser();
            assertTrue(user.isActive());
        }

        @Test
        @DisplayName("当状态为INACTIVE时，返回false")
        void shouldReturnFalseWhenInactive() {
            User user = createTestUser();
            user.setStatus(UserStatus.INACTIVE);
            assertFalse(user.isActive());
        }

        @Test
        @DisplayName("当状态为LOCKED时，返回false")
        void shouldReturnFalseWhenLocked() {
            User user = createTestUser();
            user.setStatus(UserStatus.LOCKED);
            assertFalse(user.isActive());
        }

        @Test
        @DisplayName("当deleted为true时，返回false")
        void shouldReturnFalseWhenDeleted() {
            User user = createTestUser();
            user.setDeleteFlag("Y");
            assertFalse(user.isActive());
        }

        @Test
        @DisplayName("当deleted为null时，返回true")
        void shouldReturnTrueWhenDeletedIsNull() {
            User user = createTestUser();
            user.setDeleteFlag("Y");
            assertTrue(user.isActive());
        }
    }

    @Nested
    @DisplayName("activate 方法测试")
    class ActivateTest {

        @Test
        @DisplayName("激活用户后状态变为ACTIVE")
        void shouldSetStatusToActive() {
            User user = createTestUser();
            user.setStatus(UserStatus.INACTIVE);
            user.activate();
            assertEquals(UserStatus.ACTIVE, user.getStatus());
        }

        @Test
        @DisplayName("激活用户后updatedAt被更新")
        void shouldUpdateUpdatedAt() throws InterruptedException {
            User user = createTestUser();
            LocalDateTime originalUpdatedAt = user.getLastUpdateDateTime();
            Thread.sleep(10);
            user.activate();
            assertTrue(user.getLastUpdateDateTime().isAfter(originalUpdatedAt));
        }
    }

    @Nested
    @DisplayName("deactivate 方法测试")
    class DeactivateTest {

        @Test
        @DisplayName("停用用户后状态变为INACTIVE")
        void shouldSetStatusToInactive() {
            User user = createTestUser();
            user.deactivate();
            assertEquals(UserStatus.INACTIVE, user.getStatus());
        }

        @Test
        @DisplayName("停用用户后updatedAt被更新")
        void shouldUpdateUpdatedAt() throws InterruptedException {
            User user = createTestUser();
            LocalDateTime originalUpdatedAt = user.getLastUpdateDateTime();
            Thread.sleep(10);
            user.deactivate();
            assertTrue(user.getLastUpdateDateTime().isAfter(originalUpdatedAt));
        }
    }

    @Nested
    @DisplayName("markAsDeleted 方法测试")
    class MarkAsDeletedTest {

        @Test
        @DisplayName("标记删除后deleted变为true")
        void shouldSetDeletedToTrue() {
            User user = createTestUser();
            user.markAsDeleted();
            assertEquals("Y", user.getDeleteFlag());
        }

        @Test
        @DisplayName("标记删除后updatedAt被更新")
        void shouldUpdateUpdatedAt() throws InterruptedException {
            User user = createTestUser();
            LocalDateTime originalUpdatedAt = user.getLastUpdateDateTime();
            Thread.sleep(10);
            user.markAsDeleted();
            assertTrue(user.getLastUpdateDateTime().isAfter(originalUpdatedAt));
        }
    }

    @Nested
    @DisplayName("updateProfile 方法测试")
    class UpdateProfileTest {

        @Test
        @DisplayName("更新昵称和头像")
        void shouldUpdateNicknameAndAvatar() {
            User user = createTestUser();
            user.updateProfile("New Nickname", "new-avatar-url");
            assertEquals("New Nickname", user.getNickname());
            assertEquals("new-avatar-url", user.getAvatar());
        }

        @Test
        @DisplayName("昵称为null时不更新")
        void shouldNotUpdateNicknameWhenNull() {
            User user = createTestUser();
            String originalNickname = user.getNickname();
            user.updateProfile(null, "new-avatar-url");
            assertEquals(originalNickname, user.getNickname());
            assertEquals("new-avatar-url", user.getAvatar());
        }

        @Test
        @DisplayName("昵称为空字符串时不更新")
        void shouldNotUpdateNicknameWhenBlank() {
            User user = createTestUser();
            String originalNickname = user.getNickname();
            user.updateProfile("  ", "new-avatar-url");
            assertEquals(originalNickname, user.getNickname());
        }

        @Test
        @DisplayName("头像为null时不更新")
        void shouldNotUpdateAvatarWhenNull() {
            User user = createTestUser();
            user.setAvatar("original-avatar");
            user.updateProfile("New Nickname", null);
            assertEquals("New Nickname", user.getNickname());
            assertEquals("original-avatar", user.getAvatar());
        }

        @Test
        @DisplayName("头像为空字符串时不更新")
        void shouldNotUpdateAvatarWhenBlank() {
            User user = createTestUser();
            user.setAvatar("original-avatar");
            user.updateProfile("New Nickname", "  ");
            assertEquals("New Nickname", user.getNickname());
            assertEquals("original-avatar", user.getAvatar());
        }

        @Test
        @DisplayName("更新后updatedAt被更新")
        void shouldUpdateUpdatedAt() throws InterruptedException {
            User user = createTestUser();
            LocalDateTime originalUpdatedAt = user.getLastUpdateDateTime();
            Thread.sleep(10);
            user.updateProfile("New Nickname", "new-avatar-url");
            assertTrue(user.getLastUpdateDateTime().isAfter(originalUpdatedAt));
        }
    }

    @Nested
    @DisplayName("changePassword 方法测试")
    class ChangePasswordTest {

        @Test
        @DisplayName("密码被更新")
        void shouldUpdatePassword() {
            User user = createTestUser();
            user.changePassword("newEncodedPassword");
            assertEquals("newEncodedPassword", user.getPassword());
        }

        @Test
        @DisplayName("更新密码后updatedAt被更新")
        void shouldUpdateUpdatedAt() throws InterruptedException {
            User user = createTestUser();
            LocalDateTime originalUpdatedAt = user.getLastUpdateDateTime();
            Thread.sleep(10);
            user.changePassword("newEncodedPassword");
            assertTrue(user.getLastUpdateDateTime().isAfter(originalUpdatedAt));
        }
    }
}
