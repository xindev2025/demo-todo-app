package dev.xin.demo_todo_app.modules.task.dto;

import java.util.UUID;

public record TaskSummaryDTO(
        UUID id,
        String title) {

}
