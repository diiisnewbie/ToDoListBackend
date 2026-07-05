package iuh.fit.todolistbackend.mapper;

import iuh.fit.todolistbackend.dto.request.ToDoRequest;
import iuh.fit.todolistbackend.dto.request.ToDoUpdateRequest;
import iuh.fit.todolistbackend.dto.response.ToDoResponse;
import iuh.fit.todolistbackend.entity.ToDo;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ToDoMapper {
    ToDo toToDo(ToDoRequest toDoRequest);

    @Mapping(
            target = "overdue",
            expression = "java(toDo.getStatus() != ToDoStatus.DONE "
                    + "&& toDo.getDueDate() != null "
                    + "&& toDo.getDueDate().before(new java.util.Date()))"
    )
    ToDoResponse toToDoResponse(ToDo toDo);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "status", source = "toDoUpdateRequest.status")
    @Mapping(target = "priority", source = "toDoUpdateRequest.priority")
    @Mapping(target = "title", source = "toDoUpdateRequest.title")
    @Mapping(target = "description", source = "toDoUpdateRequest.description")
    @Mapping(target = "dueDate", source = "toDoUpdateRequest.dueDate")
    void updateToDoFromRequest(@MappingTarget ToDo toDo, ToDoUpdateRequest toDoUpdateRequest);
}
