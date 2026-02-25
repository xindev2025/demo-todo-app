package dev.xin.demo_todo_app.common.error_handler;

// Structured Error Response object
public record ErrorResponse(
        int status,
        String message,
        long timestamp) {
}
