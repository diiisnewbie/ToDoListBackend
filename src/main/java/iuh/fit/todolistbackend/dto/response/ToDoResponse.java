package iuh.fit.todolistbackend.dto.response;

import iuh.fit.todolistbackend.entity.enums.PriorityEnum;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;

import java.util.Date;

public record ToDoResponse (
    String id,
    String title,
    String description,
    ToDoStatus status,
    PriorityEnum priority,
    Date dueDate,
    Integer position,
    Boolean overdue,
    Date createdAt
){
}
