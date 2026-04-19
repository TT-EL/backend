package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.user.model.User;
import com.tongyin.domain.user.model.UserStatus;
import com.tongyin.infrastructure.persistence.po.UserPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * 用户领域模型与持久化对象转换器
 */
@Mapper(componentModel = "spring")
public interface UserConverter {

    @Mapping(target = "status", source = "status", qualifiedByName = "statusToString")
    @Mapping(target = "deleteFlag", source = "deleteFlag")
    UserPO toPO(User user);

    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatus")
    @Mapping(target = "deleteFlag", source = "deleteFlag")
    User toDomain(UserPO po);

    @Named("statusToString")
    default String statusToString(UserStatus status) {
        return status != null ? status.name() : UserStatus.ACTIVE.name();
    }

    @Named("stringToStatus")
    default UserStatus stringToStatus(String status) {
        if (status == null) {
            return UserStatus.ACTIVE;
        }
        try {
            return UserStatus.valueOf(status);
        } catch (IllegalArgumentException e) {
            return UserStatus.ACTIVE;
        }
    }
}