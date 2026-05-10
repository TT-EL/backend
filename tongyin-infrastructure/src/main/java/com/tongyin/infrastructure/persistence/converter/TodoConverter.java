package com.tongyin.infrastructure.persistence.converter;

import com.tongyin.domain.todo.model.Todo;
import com.tongyin.infrastructure.persistence.po.TodoPO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TodoConverter {

    @Mapping(source = "todoId", target = "id")
    @Mapping(source = "createDateTime", target = "createdAt")
    @Mapping(source = "lastUpdateDateTime", target = "updatedAt")
    TodoPO toPO(Todo todo);

    @Mapping(source = "id", target = "todoId")
    @Mapping(source = "createdAt", target = "createDateTime")
    @Mapping(source = "updatedAt", target = "lastUpdateDateTime")
    Todo toDomain(TodoPO po);
}