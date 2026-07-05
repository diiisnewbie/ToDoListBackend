package iuh.fit.todolistbackend.exception;

import iuh.fit.todolistbackend.dto.response.ApiResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ApiResponse<Void> handleNotFound(ResourceNotFoundException ex) {
        return ApiResponse.<Void>builder()
                .code(1001)
                .message(ex.getMessage())
                .build();
    }

    @ExceptionHandler(BadRequestException.class)
    public ApiResponse<Void> handleBadRequest(BadRequestException ex) {
        return ApiResponse.<Void>builder()
                .code(1002)
                .message(ex.getMessage())
                .build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));

        return ApiResponse.<Map<String, String>>builder()
                .code(1003)
                .message("Validation failed")
                .result(errors)
                .build();
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<Map<String, String>> handleConstraintViolation(ConstraintViolationException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getConstraintViolations().forEach(v -> {
            String field = v.getPropertyPath()
                    .toString()
                    .replaceAll(".*\\.", ""); // lấy field cuối
            String message = v.getMessage();
            errors.put(field, message);
        });

        return ApiResponse.<Map<String, String>>builder()
                .code(1003)
                .message("Validation failed")
                .result(errors)
                .build();
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<Void> handleGeneral(Exception ex) {
        ex.printStackTrace(); // hoặc logger.error

        return ApiResponse.<Void>builder()
                .code(9999)
                .message("Internal server error")
                .build();
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ApiResponse<Void> handleJsonError(Exception ex) {
        return ApiResponse.<Void>builder()
                .code(1004)
                .message("Invalid JSON format")
                .build();
    }
}