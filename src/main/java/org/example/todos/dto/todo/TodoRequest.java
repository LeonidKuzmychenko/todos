package org.example.todos.dto.todo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Запрос на создание задачи")
public class TodoRequest {

    @Schema(description = "Название задачи (до 100 символов", example = "Купить молоко")
    @NotBlank(message = "Title must not be blank")
    @Size(max = 100, message = "Title must be at most 100 characters")
    private String title;

    @Schema(description = "Подробное описание задачи", example = "Купить безлактозное молоко в ТЦ")
    @Size(max = 500, message = "Description must be at most 500 characters")
    private String description;

    @Schema(description = "Статус выполнения задачи", example = "true")
    @NotNull(message = "Done status must not be null")
    private Boolean done;
}
