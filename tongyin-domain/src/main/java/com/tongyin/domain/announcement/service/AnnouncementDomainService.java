package com.tongyin.domain.announcement.service;

import com.tongyin.domain.announcement.model.Announcement;
import com.tongyin.domain.announcement.repository.AnnouncementRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 公告领域服务，封装公告创建、发布和管理等核心业务规则。
 */
@Service
public class AnnouncementDomainService {

    private final AnnouncementRepository announcementRepository;

    public AnnouncementDomainService(AnnouncementRepository announcementRepository) {
        this.announcementRepository = announcementRepository;
    }

    public Announcement createAnnouncement(String title, String content, String type,
                                            String publisher, Boolean isTop) {
        Announcement announcement = Announcement.builder()
                .title(title)
                .content(content)
                .type(type != null ? type : Announcement.TYPE_INFO)
                .publisher(publisher)
                .publishTime(LocalDateTime.now())
                .isTop(isTop != null ? isTop : false)
                .status(Announcement.STATUS_PUBLISHED)
                .createDateTime(LocalDateTime.now())
                .lastUpdateDateTime(LocalDateTime.now())
                .build();

        return announcementRepository.save(announcement);
    }

    public Announcement getAnnouncementById(Long announcementId) {
        return announcementRepository.findById(announcementId)
                .orElseThrow(() -> new IllegalArgumentException("公告不存在"));
    }

    public Announcement updateAnnouncement(Long announcementId, String title, String content,
                                            String type, Boolean isTop) {
        Announcement announcement = getAnnouncementById(announcementId);
        announcement.updateBasicInfo(title, content, type, isTop);
        return announcementRepository.save(announcement);
    }

    public void deleteAnnouncement(Long announcementId) {
        announcementRepository.deleteById(announcementId);
    }

    public List<Announcement> listAllAnnouncements() {
        return announcementRepository.findByStatus(Announcement.STATUS_PUBLISHED);
    }

    public List<Announcement> listTopAnnouncements(int limit) {
        return announcementRepository.findTopAnnouncements(limit);
    }
}