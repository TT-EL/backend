package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.AnnouncementPO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface AnnouncementMapper extends BaseMapper<AnnouncementPO> {

    List<AnnouncementPO> selectAll();

    List<AnnouncementPO> selectByStatus(String status);

    List<AnnouncementPO> selectTopAnnouncements(String status, int limit);
}