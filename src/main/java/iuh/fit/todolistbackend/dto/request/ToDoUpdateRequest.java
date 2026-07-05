package iuh.fit.todolistbackend.dto.request;

import iuh.fit.todolistbackend.entity.enums.PriorityEnum;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Size;

import java.util.Date;

public record ToDoUpdateRequest(

        @Size(max = 255, message = "Title tối đa 255 ký tự")
        String title,

        @Size(max = 255, message = "Description tối đa 255 ký tự")
        String description,

        ToDoStatus status,
        PriorityEnum priority,
        @FutureOrPresent(message = "Due date phải là ngày hiện tại hoặc trong tương lai")
        Date dueDate
) {}
