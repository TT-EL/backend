package com.tongyin.domain.todo.service;

import com.tongyin.domain.todo.model.Todo;
import com.tongyin.domain.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 待办事项领域服务，封装待办创建、完成和管理等核心业务规则。
 */
@Service
public class TodoDomainService {

    private final TodoRepository todoRepository;

    public TodoDomainService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public Todo createTodo(Long userId, String title, String description, String category,
                            String priority, LocalDateTime dueDate, String link) {
        Todo todo = Todo.builder()
                .userId(userId)
                .title(title)
                .description(description)
                .category(category != null ? category : Todo.CATEGORY_SYSTEM)
                .priority(priority != null ? priority : Todo.PRIORITY_MEDIUM)
                .dueDate(dueDate)
                .link(link)
                .isCompleted(false)
                .createDateTime(LocalDateTime.now())
                .lastUpdateDateTime(LocalDateTime.now())
                .build();

        return todoRepository.save(todo);
    }

    public Todo getTodoById(Long todoId) {
        return todoRepository.findById(todoId)
                .orElseThrow(() -> new IllegalArgumentException("待办不存在"));
    }

    public Todo updateTodo(Long todoId, String title, String description, String category,
                            String priority, LocalDateTime dueDate, String link) {
        Todo todo = getTodoById(todoId);
        todo.updateBasicInfo(title, description, category, priority, dueDate, link);
        return todoRepository.save(todo);
    }

    public void completeTodo(Long todoId) {
        todoRepository.updateCompleted(todoId);
    }

    public void uncompleteTodo(Long todoId) {
        Todo todo = getTodoById(todoId);
        todo.markAsUncompleted();
        todoRepository.save(todo);
    }

    public void deleteTodo(Long todoId) {
        todoRepository.updateDeleted(todoId);
    }

    public List<Todo> listTodosByUser(Long userId) {
        return todoRepository.findByUserId(userId);
    }

    public List<Todo> listUncompletedTodosByUser(Long userId) {
        return todoRepository.findByUserIdAndIsCompleted(userId, false);
    }

    public List<Todo> listCompletedTodosByUser(Long userId) {
        return todoRepository.findByUserIdAndIsCompleted(userId, true);
    }
}