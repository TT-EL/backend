package com.tongyin.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tongyin.infrastructure.persistence.po.TodoPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface TodoMapper extends BaseMapper<TodoPO> {

    List<TodoPO> selectByUserId(Long userId);

    List<TodoPO> selectByUserIdAndIsCompleted(Long userId, Boolean isCompleted);

    List<TodoPO> selectByUserIdAndCategory(Long userId, String category);

    @Update("UPDATE ty_todo_t SET is_completed = true, completed_at = NOW(), updated_at = NOW() WHERE id = #{id} AND deleted = false")
    int updateCompleted(@Param("id") Long id);

    @Update("UPDATE ty_todo_t SET deleted = true, updated_at = NOW() WHERE id = #{id} AND deleted = false")
    int updateDeleted(@Param("id") Long id);
}