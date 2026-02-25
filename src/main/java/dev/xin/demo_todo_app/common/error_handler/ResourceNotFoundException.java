package dev.xin.demo_todo_app.common.error_handler;

// Custom Exception for Resource Not Found
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}