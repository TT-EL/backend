package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.announcement.model.Announcement;
import com.tongyin.infrastructure.persistence.po.AnnouncementPO;
import org.springframework.stereotype.Component;

@Component
public class AnnouncementConverter {

    public AnnouncementPO toPO(Announcement announcement) {
        if (announcement == null) return null;
        return AnnouncementPO.builder()
                .id(announcement.getAnnouncementId())
                .title(announcement.getTitle())
                .content(announcement.getContent())
                .type(announcement.getType())
                .publisher(announcement.getPublisher())
                .publishTime(announcement.getPublishTime())
                .isTop(announcement.getIsTop())
                .status(announcement.getStatus())
                .createdAt(announcement.getCreateDateTime())
                .updatedAt(announcement.getLastUpdateDateTime())
                .build();
    }

    public Announcement toDomain(AnnouncementPO po) {
        if (po == null) return null;
        return Announcement.builder()
                .announcementId(po.getId())
                .title(po.getTitle())
                .content(po.getContent())
                .type(po.getType())
                .publisher(po.getPublisher())
                .publishTime(po.getPublishTime())
                .isTop(po.getIsTop())
                .status(po.getStatus())
                .createDateTime(po.getCreatedAt())
                .lastUpdateDateTime(po.getUpdatedAt())
                .build();
    }
}