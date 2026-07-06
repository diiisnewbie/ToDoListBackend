package iuh.fit.todolistbackend.service;

import iuh.fit.todolistbackend.dto.request.MoveTodoRequest;
import iuh.fit.todolistbackend.dto.request.ReorderRequest;
import iuh.fit.todolistbackend.dto.request.ToDoRequest;
import iuh.fit.todolistbackend.dto.request.ToDoUpdateRequest;
import iuh.fit.todolistbackend.dto.response.ToDoResponse;
import iuh.fit.todolistbackend.entity.enums.SortBy;
import iuh.fit.todolistbackend.entity.enums.SortDirection;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;

import java.util.List;
import java.util.Set;

public interface ToDoService {

    ToDoResponse createToDo(ToDoRequest toDoRequest);

    ToDoResponse updateToDo(String id, ToDoUpdateRequest toDoUpdateRequest);

    void deleteToDo(String id);

    List<ToDoResponse> getAllToDos(String search, ToDoStatus status);

    void reorder(List<ReorderRequest> reorderRequests);

    void move(String id, MoveTodoRequest request);

    List<ToDoResponse> getAll(String search, ToDoStatus status, SortDirection sortDirection, SortBy sortBy);
}
