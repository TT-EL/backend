package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.todo.model.Todo;
import com.tongyin.infrastructure.persistence.po.TodoPO;
import org.springframework.stereotype.Component;

@Component
public class TodoConverter {

    public TodoPO toPO(Todo todo) {
        if (todo == null) return null;
        return TodoPO.builder()
                .id(todo.getTodoId())
                .userId(todo.getUserId())
                .title(todo.getTitle())
                .description(todo.getDescription())
                .category(todo.getCategory())
                .priority(todo.getPriority())
                .dueDate(todo.getDueDate())
                .link(todo.getLink())
                .isCompleted(todo.getIsCompleted())
                .completedAt(todo.getCompletedAt())
                .createdAt(todo.getCreateDateTime())
                .updatedAt(todo.getLastUpdateDateTime())
                .build();
    }

    public Todo toDomain(TodoPO po) {
        if (po == null) return null;
        return Todo.builder()
                .todoId(po.getId())
                .userId(po.getUserId())
                .title(po.getTitle())
                .description(po.getDescription())
                .category(po.getCategory())
                .priority(po.getPriority())
                .dueDate(po.getDueDate())
                .link(po.getLink())
                .isCompleted(po.getIsCompleted())
                .completedAt(po.getCompletedAt())
                .createDateTime(po.getCreatedAt())
                .lastUpdateDateTime(po.getUpdatedAt())
                .build();
    }
}