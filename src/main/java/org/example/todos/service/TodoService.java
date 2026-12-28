package org.example.todos.service;

import lombok.RequiredArgsConstructor;
import org.example.todos.dto.todo.TodoRequest;
import org.example.todos.dto.todo.TodoResponse;
import org.example.todos.dto.todo.TodoUpdateRequest;
import org.example.todos.entity.Todo;
import org.example.todos.mapper.TodoMapper;
import org.example.todos.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoService {

    private final TodoRepository repository;
    private final TodoMapper mapper;

    public Optional<TodoResponse> get(Long id){
        Optional<Todo> byId = repository.findById(id);
        if (byId.isPresent()) {
            TodoResponse response = mapper.toResponse(byId.get());
            return Optional.of(response);
        } else {
            return Optional.empty();
        }
    }

    public List<TodoResponse> getAll(){
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .toList();
    }

    public TodoResponse put(TodoUpdateRequest request){
        Todo entity = mapper.toEntity(request);
        Todo save = repository.save(entity);
        return mapper.toResponse(save);
    }

    public Optional<TodoResponse> post(TodoRequest request){
        Optional<Todo> existedTodo = repository.findByTitleIgnoreCase(request.getTitle());
        if (existedTodo.isPresent()) {
            return Optional.empty();
        }
        Todo entity = mapper.toEntity(request);
        Todo save = repository.save(entity);
        TodoResponse response = mapper.toResponse(save);
        return Optional.of(response);
    }

    public boolean delete(Long id){
        Optional<Todo> byId = repository.findById(id);
        if (byId.isEmpty()) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    @Transactional
    public void deleteAllByDoneIsTrue(){
        repository.deleteAllByDoneIsTrue();
    }
}
