package com.example.todoapp;

import java.time.LocalDate;
import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface TodoMapper {

    List<Todo> search(
            @Param("keyword") String keyword,
            @Param("category") String category,
            @Param("order") String order,
            @Param("from") LocalDate from,
            @Param("to") LocalDate to,
            @Param("includeCompleted") Boolean includeCompleted,
            @Param("limit") Integer limit,
            @Param("offset") Integer offset,
            @Param("trash") boolean trash);

    int countForList(
            @Param("keyword") String keyword,
            @Param("category") String category,
            @Param("includeCompleted") boolean includeCompleted,
            @Param("trash") boolean trash);

    int insert(Todo todo);

    Todo findById(Long id);

    Todo findDeletedById(Long id);

    int update(Todo todo);

    int deleteById(Long id);

    int restoreById(Long id);

    int togglePinned(Long id);
}
