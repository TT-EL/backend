package com.tongyin.domain.announcement.repository;

import com.tongyin.domain.announcement.model.Announcement;

import java.util.List;
import java.util.Optional;

/**
 * 公告仓储接口，定义公告聚合根的持久化契约。
 */
public interface AnnouncementRepository {

    Announcement save(Announcement announcement);

    Optional<Announcement> findById(Long announcementId);

    List<Announcement> findAll();

    List<Announcement> findByStatus(String status);

    List<Announcement> findTopAnnouncements(int limit);

    void deleteById(Long announcementId);
}