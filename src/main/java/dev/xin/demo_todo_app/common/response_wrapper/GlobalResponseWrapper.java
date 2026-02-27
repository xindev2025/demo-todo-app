package dev.xin.demo_todo_app.common.response_wrapper;

import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice(basePackages = "dev.xin.demo_todo_app")
public class GlobalResponseWrapper implements ResponseBodyAdvice<Object> {
    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public @Nullable Object beforeBodyWrite(@Nullable Object body, MethodParameter arg1, MediaType arg2,
            Class<? extends HttpMessageConverter<?>> arg3, ServerHttpRequest arg4, ServerHttpResponse arg5) {

        if (body instanceof ApiResponse) {
            return body;
        }

        // Handle methods that return void (like a delete endpoint)
        if (body == null) {
            return ApiResponse.success(null, "Operation completed successfully");
        }

        // Wrap the payload (TaskResponseDTO, Page, etc.) in the standard format
        return ApiResponse.success(body, "Request successful");
    }

}
