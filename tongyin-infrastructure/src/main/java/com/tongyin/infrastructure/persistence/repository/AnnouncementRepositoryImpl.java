package com.tongyin.infrastructure.persistence.repository;

import com.tongyin.domain.announcement.model.Announcement;
import com.tongyin.domain.announcement.repository.AnnouncementRepository;
import com.tongyin.infrastructure.persistence.converter.AnnouncementConverter;
import com.tongyin.infrastructure.persistence.mapper.AnnouncementMapper;
import com.tongyin.infrastructure.persistence.po.AnnouncementPO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AnnouncementRepositoryImpl implements AnnouncementRepository {

    private final AnnouncementMapper announcementMapper;
    private final AnnouncementConverter announcementConverter;

    public AnnouncementRepositoryImpl(AnnouncementMapper announcementMapper, 
                                       AnnouncementConverter announcementConverter) {
        this.announcementMapper = announcementMapper;
        this.announcementConverter = announcementConverter;
    }

    @Override
    public Announcement save(Announcement announcement) {
        AnnouncementPO po = announcementConverter.toPO(announcement);
        if (po.getId() == null) {
            announcementMapper.insert(po);
        } else {
            announcementMapper.updateById(po);
        }
        return announcementConverter.toDomain(po);
    }

    @Override
    public Optional<Announcement> findById(Long announcementId) {
        AnnouncementPO po = announcementMapper.selectById(announcementId);
        return Optional.ofNullable(po).map(announcementConverter::toDomain);
    }

    @Override
    public List<Announcement> findAll() {
        List<AnnouncementPO> poList = announcementMapper.selectAll();
        return poList.stream().map(announcementConverter::toDomain).toList();
    }

    @Override
    public List<Announcement> findByStatus(String status) {
        List<AnnouncementPO> poList = announcementMapper.selectByStatus(status);
        return poList.stream().map(announcementConverter::toDomain).toList();
    }

    @Override
    public List<Announcement> findTopAnnouncements(int limit) {
        List<AnnouncementPO> poList = announcementMapper.selectTopAnnouncements(Announcement.STATUS_PUBLISHED, limit);
        return poList.stream().map(announcementConverter::toDomain).toList();
    }

    @Override
    public void deleteById(Long announcementId) {
        announcementMapper.deleteById(announcementId);
    }
}