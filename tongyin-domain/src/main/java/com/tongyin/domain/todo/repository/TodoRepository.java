package com.tongyin.domain.todo.repository;

import com.tongyin.domain.todo.model.Todo;

import java.util.List;
import java.util.Optional;

/**
 * 待办事项仓储接口，定义待办聚合根的持久化契约。
 */
public interface TodoRepository {

    Todo save(Todo todo);

    Optional<Todo> findById(Long todoId);

    List<Todo> findByUserId(Long userId);

    List<Todo> findByUserIdAndIsCompleted(Long userId, Boolean isCompleted);

    List<Todo> findByUserIdAndCategory(Long userId, String category);

    void deleteById(Long todoId);

    void updateCompleted(Long todoId);

    void updateDeleted(Long todoId);
}