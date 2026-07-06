package iuh.fit.todolistbackend.dto.request;

import iuh.fit.todolistbackend.entity.enums.ToDoStatus;

public record MoveTodoRequest(
        ToDoStatus targetStatus,
        Integer targetPosition
) {
}