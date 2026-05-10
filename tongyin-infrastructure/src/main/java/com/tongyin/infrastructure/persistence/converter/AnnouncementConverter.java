package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.announcement.model.Announcement;
import com.tongyin.infrastructure.persistence.po.AnnouncementPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AnnouncementConverter {

    @Mapping(source = "announcementId", target = "id")
    @Mapping(source = "createDateTime", target = "createdAt")
    @Mapping(source = "lastUpdateDateTime", target = "updatedAt")
    AnnouncementPO toPO(Announcement announcement);

    @Mapping(source = "id", target = "announcementId")
    @Mapping(source = "createdAt", target = "createDateTime")
    @Mapping(source = "updatedAt", target = "lastUpdateDateTime")
    Announcement toDomain(AnnouncementPO po);
}