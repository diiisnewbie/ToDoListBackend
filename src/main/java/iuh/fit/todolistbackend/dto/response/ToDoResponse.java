package iuh.fit.todolistbackend.dto.response;

import iuh.fit.todolistbackend.entity.enums.ToDoStatus;

public record ToDoResponse (
    String id,
    String title,
    String description,
    ToDoStatus status
){
}
