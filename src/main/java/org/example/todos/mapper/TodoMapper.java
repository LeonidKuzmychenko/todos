package org.example.todos.mapper;

import org.example.todos.dto.todo.TodoRequest;
import org.example.todos.dto.todo.TodoResponse;
import org.example.todos.dto.todo.TodoUpdateRequest;
import org.example.todos.entity.Todo;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class TodoMapper {

    public TodoResponse toResponse(Todo todo) {
        System.out.println("ModelMapper");
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.isDone()
        );
    }

    public Todo toEntity(TodoRequest request) {
        System.out.println("ModelMapper");
        return new Todo(
                null,
                request.getTitle().trim(),
                request.getDescription(),
                false
        );
    }

    public Todo toEntity(TodoUpdateRequest request) {
        System.out.println("ModelMapper");
        return new Todo(
                request.getId(),
                request.getTitle().trim(),
                request.getDescription(),
                request.getDone()
        );
    }
}
