package org.example.todos.dto.todo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class TodoUpdateRequest extends TodoRequest{

    @Schema(description = "Уникальный идентификатор задачи", example = "1")
    @NotNull(message = "Id must not be null")
    private Long id;
}
