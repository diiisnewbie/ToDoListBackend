package iuh.fit.todolistbackend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ToDoRequest (
        @NotBlank(message = "Title is required")
        @Size(max = 255, message = "Title tối đa 255 ký tự")
    String title,
        @Size(max = 255, message = "Description tối đa 255 ký tự")
    String description
){}
