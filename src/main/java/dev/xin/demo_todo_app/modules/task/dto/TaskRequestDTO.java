package dev.xin.demo_todo_app.modules.task.dto;

import java.time.LocalDateTime;

import dev.xin.demo_todo_app.modules.task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDTO {
    @NotBlank(message = "Title must not be empty")
    @Size(max = 100, message = "Title must not exceed 100 characters")
    private String title;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Task status must not be empty")
    @Pattern(regexp = "^(OPEN|IN_PROGRESS|COMPLETED|BACKLOG|CANCELLED)$", message = "Invalid status")
    private String status;

    private LocalDateTime dueDate;
}
