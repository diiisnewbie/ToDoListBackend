package iuh.fit.todolistbackend.dto.request;

import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import jakarta.validation.constraints.Size;

public record ToDoUpdateRequest(

        @Size(max = 255, message = "Title tối đa 255 ký tự")
        String title,

        @Size(max = 255, message = "Description tối đa 255 ký tự")
        String description,

        ToDoStatus status
) {}
