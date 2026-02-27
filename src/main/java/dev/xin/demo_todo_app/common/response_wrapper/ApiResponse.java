package dev.xin.demo_todo_app.common.response_wrapper;

import java.time.Instant;

public record ApiResponse<T>(
        String status,
        String message,
        T data,
        Instant timestamp) {

    // static factory method

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<T>("success", message, data, Instant.now());
    }

    public static <T> ApiResponse<T> error(String message, T data) {
        return new ApiResponse<T>("error", message, data, Instant.now());
    }
}
