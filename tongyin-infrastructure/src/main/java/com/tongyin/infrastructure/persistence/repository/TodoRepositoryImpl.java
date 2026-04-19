package com.tongyin.infrastructure.persistence.repository;

import com.tongyin.domain.todo.model.Todo;
import com.tongyin.domain.todo.repository.TodoRepository;
import com.tongyin.infrastructure.persistence.converter.TodoConverter;
import com.tongyin.infrastructure.persistence.mapper.TodoMapper;
import com.tongyin.infrastructure.persistence.po.TodoPO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TodoRepositoryImpl implements TodoRepository {

    private final TodoMapper todoMapper;
    private final TodoConverter todoConverter;

    public TodoRepositoryImpl(TodoMapper todoMapper, TodoConverter todoConverter) {
        this.todoMapper = todoMapper;
        this.todoConverter = todoConverter;
    }

    @Override
    public Todo save(Todo todo) {
        TodoPO po = todoConverter.toPO(todo);
        if (po.getId() == null) {
            todoMapper.insert(po);
        } else {
            todoMapper.updateById(po);
        }
        return todoConverter.toDomain(po);
    }

    @Override
    public Optional<Todo> findById(Long todoId) {
        TodoPO po = todoMapper.selectById(todoId);
        return Optional.ofNullable(po).map(todoConverter::toDomain);
    }

    @Override
    public List<Todo> findByUserId(Long userId) {
        List<TodoPO> poList = todoMapper.selectByUserId(userId);
        return poList.stream().map(todoConverter::toDomain).toList();
    }

    @Override
    public List<Todo> findByUserIdAndIsCompleted(Long userId, Boolean isCompleted) {
        List<TodoPO> poList = todoMapper.selectByUserIdAndIsCompleted(userId, isCompleted);
        return poList.stream().map(todoConverter::toDomain).toList();
    }

    @Override
    public List<Todo> findByUserIdAndCategory(Long userId, String category) {
        List<TodoPO> poList = todoMapper.selectByUserIdAndCategory(userId, category);
        return poList.stream().map(todoConverter::toDomain).toList();
    }

    @Override
    public void deleteById(Long todoId) {
        todoMapper.updateDeleted(todoId);
    }

    @Override
    public void updateCompleted(Long todoId) {
        todoMapper.updateCompleted(todoId);
    }

    @Override
    public void updateDeleted(Long todoId) {
        todoMapper.updateDeleted(todoId);
    }
}