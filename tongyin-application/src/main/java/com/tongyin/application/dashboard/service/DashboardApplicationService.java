package com.tongyin.application.dashboard.service;

import com.tongyin.application.dashboard.dto.AnnouncementResponse;
import com.tongyin.application.dashboard.dto.DashboardStatsResponse;
import com.tongyin.application.dashboard.dto.TodoResponse;
import com.tongyin.domain.announcement.model.Announcement;
import com.tongyin.domain.announcement.service.AnnouncementDomainService;
import com.tongyin.domain.todo.model.Todo;
import com.tongyin.domain.todo.service.TodoDomainService;
import com.tongyin.infrastructure.persistence.mapper.StatsMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardApplicationService {

    private final AnnouncementDomainService announcementDomainService;
    private final TodoDomainService todoDomainService;
    private final StatsMapper statsMapper;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public DashboardApplicationService(AnnouncementDomainService announcementDomainService,
                                         TodoDomainService todoDomainService,
                                         StatsMapper statsMapper) {
        this.announcementDomainService = announcementDomainService;
        this.todoDomainService = todoDomainService;
        this.statsMapper = statsMapper;
    }

    public List<AnnouncementResponse> getAnnouncements(Integer limit, Boolean unreadOnly) {
        List<Announcement> announcements = announcementDomainService.listTopAnnouncements(
                limit != null ? limit : 10
        );
        return announcements.stream()
                .map(this::toAnnouncementResponse)
                .collect(Collectors.toList());
    }

    public void markAnnouncementAsRead(Long announcementId) {
        // TODO: 实现用户已读状态记录
    }

    public void markAllAnnouncementsAsRead() {
        // TODO: 实现用户已读状态记录
    }

    public List<TodoResponse> getTodos(Long userId, Integer limit, Boolean uncompletedOnly) {
        List<Todo> todos;
        if (Boolean.TRUE.equals(uncompletedOnly)) {
            todos = todoDomainService.listUncompletedTodosByUser(userId);
        } else {
            todos = todoDomainService.listTodosByUser(userId);
        }
        
        if (limit != null && limit > 0 && todos.size() > limit) {
            todos = todos.subList(0, limit);
        }
        
        return todos.stream()
                .map(this::toTodoResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void completeTodo(Long todoId) {
        todoDomainService.completeTodo(todoId);
    }

    @Transactional
    public void deleteTodo(Long todoId) {
        todoDomainService.deleteTodo(todoId);
    }

    public DashboardStatsResponse getStats() {
        return DashboardStatsResponse.builder()
                .totalCompanies(statsMapper.countCompanies())
                .totalPersonnel(statsMapper.countPersonnel())
                .totalCertificates(statsMapper.countCertificates())
                .totalQualifications(statsMapper.countQualifications())
                .totalSafetyLicenses(statsMapper.countSafetyLicenses())
                .expiringCertificates(statsMapper.countExpiringCertificates())
                .expiringQualifications(statsMapper.countExpiringQualifications())
                .expiringSafetyLicenses(statsMapper.countExpiringSafetyLicenses())
                .build();
    }

    private AnnouncementResponse toAnnouncementResponse(Announcement announcement) {
        AnnouncementResponse response = new AnnouncementResponse();
        response.setId(announcement.getAnnouncementId());
        response.setTitle(announcement.getTitle());
        response.setContent(announcement.getContent());
        response.setType(announcement.getType());
        response.setPublisher(announcement.getPublisher());
        response.setIsTop(announcement.getIsTop());
        response.setIsRead(false); // TODO: 根据用户已读状态设置
        
        if (announcement.getPublishTime() != null) {
            response.setPublishTime(announcement.getPublishTime().format(formatter));
        }
        
        return response;
    }

    private TodoResponse toTodoResponse(Todo todo) {
        TodoResponse response = new TodoResponse();
        response.setId(todo.getTodoId());
        response.setTitle(todo.getTitle());
        response.setDescription(todo.getDescription());
        response.setCategory(todo.getCategory());
        response.setPriority(todo.getPriority());
        response.setLink(todo.getLink());
        response.setIsCompleted(todo.getIsCompleted());
        
        if (todo.getDueDate() != null) {
            response.setDueDate(todo.getDueDate().format(formatter));
        }
        if (todo.getCreateDateTime() != null) {
            response.setCreateTime(todo.getCreateDateTime().format(formatter));
        }
        
        return response;
    }
}