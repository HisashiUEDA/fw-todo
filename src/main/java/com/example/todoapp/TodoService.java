package com.example.todoapp;

import java.time.LocalDate;
import java.util.List;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TodoService {

    private final TodoMapper todoMapper;

    public TodoService(TodoMapper todoMapper) {
        this.todoMapper = todoMapper;
    }

    public List<Todo> search(String keyword, String category, String order) {
        return search(keyword, category, order, null, null);
    }

    public List<Todo> search(
            String keyword, String category, String order, LocalDate from, LocalDate to) {
        return todoMapper.search(keyword, category, order, from, to, null, null, null);
    }

    public List<Todo> searchForList(
            String keyword, String category, String order, boolean includeCompleted,
            int page, int pageSize) {
        int offset = (page - 1) * pageSize;
        return todoMapper.search(
                keyword, category, order, null, null, includeCompleted, pageSize, offset);
    }

    public int countForList(String keyword, String category, boolean includeCompleted) {
        return todoMapper.countForList(keyword, category, includeCompleted);
    }

    public Todo findById(Long id) {
        return todoMapper.findById(id);
    }

    public int create(Todo todo) {
        int result = todoMapper.insert(todo);
        log.info("登録 id={}", todo.getId());
        return result;
    }

    public int update(Todo todo) {
        int result = todoMapper.update(todo);
        log.info("編集 id={}", todo.getId());
        return result;
    }

    public int delete(Long id) {
        int result = todoMapper.deleteById(id);
        log.info("削除 id={}", id);
        return result;
    }
}
