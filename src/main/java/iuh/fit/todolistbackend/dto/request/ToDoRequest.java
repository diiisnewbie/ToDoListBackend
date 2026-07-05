package iuh.fit.todolistbackend.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Date;

public record ToDoRequest (
        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title tối đa 255 ký tự")
    String title,
        @Size(max = 255, message = "Description tối đa 255 ký tự")
    String description,
        @FutureOrPresent(message = "Due date must be today or in the future")
        Date dueDate
){}
