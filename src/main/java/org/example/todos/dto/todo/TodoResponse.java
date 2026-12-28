package org.example.todos.dto.todo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TodoResponse {
    @Schema(description = "Уникальный идентификатор задачи", example = "1")
    private Long id;

    @Schema(description = "Название задачи", example = "Купить продукты")
    private String title;

    @Schema(description = "Описание задачи", example = "Молоко, хлеб и яблоки")
    private String description;

    @Schema(description = "Статус выполнения задачи", example = "false")
    private boolean done;
}