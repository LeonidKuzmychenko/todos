package org.example.todos.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.todos.dto.todo.TodoRequest;
import org.example.todos.dto.todo.TodoResponse;
import org.example.todos.dto.todo.TodoUpdateRequest;
import org.example.todos.mapper.TodoMapper;
import org.example.todos.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/todo")
@Tag(name = "Todos", description = "Операции с задачами")
public class TodoController {

    @Autowired
    private TodoService service;

    @Autowired
    private TodoMapper todoMapper;

    @Operation(summary = "Поиск задачи по ID", description = "Находит существующий задача по ID и возвращает ее")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Задача с запрашиваемым ID найдена"),
            @ApiResponse(responseCode = "404", description = "Задача с запрашиваемым ID не найдена")
    })
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> get(@PathVariable Long id){
        Optional<TodoResponse> todoResponse = service.get(id);
        if (todoResponse.isPresent()){
            TodoResponse todoResponse1 = todoResponse.get();
            return new ResponseEntity<>(todoResponse1, HttpStatus.OK);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    @Operation(summary = "Получить задачи", description = "Получаем список всех задач и возвращает его")
    @ApiResponse(responseCode = "200", description = "Список задач получен")
    @GetMapping
    public List<TodoResponse> getAll(){
        return service.getAll();
    }

    @Operation(summary = "Редактировать задачу", description = "Изменяет данные существующей задачи и возвращает ее")
    @ApiResponse(responseCode = "200", description = "Задача изменена")
    @PutMapping()
    public TodoResponse put(@RequestBody TodoUpdateRequest request){
        return service.put(request);
    }

    @Operation(summary = "Создать задачу", description = "Создаёт новую задачу и возвращает её")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Задача создана"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации", content = @Content),
            @ApiResponse(responseCode = "409", description = "Задача уже существует", content = @Content)
    })
    @PostMapping
    public ResponseEntity<TodoResponse> post(@RequestBody TodoRequest request){
        Optional<TodoResponse> todoO = service.post(request);
        if (todoO.isPresent()){
            return new ResponseEntity<>(todoO.get(), HttpStatus.CREATED);
        }
        else {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }

    @Operation(summary = "Удаление задачи по ID", description = "Удаляет задачу и ничего не возвращает")
    @ApiResponses({
    @ApiResponse(responseCode = "204", description = "Задача удалена"),
    @ApiResponse(responseCode = "404", description = "Задача с таким ID не найдена")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long number) {
        boolean isDeleted = service.delete(number);
        if (isDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Удаление выполненных задач", description = "Удаляет все задачи со статусом (done = true и ничего не возвращает")
    @ApiResponse(responseCode = "204", description = "Все задачи помеченные как исполненные, успешно удалены")
    @DeleteMapping
    public void deleteAll(){
        service.deleteAllByDoneIsTrue();
    }
}
