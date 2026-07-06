package iuh.fit.todolistbackend.controller;

import iuh.fit.todolistbackend.dto.request.MoveTodoRequest;
import iuh.fit.todolistbackend.dto.request.ReorderRequest;
import iuh.fit.todolistbackend.dto.request.ToDoRequest;
import iuh.fit.todolistbackend.dto.request.ToDoUpdateRequest;
import iuh.fit.todolistbackend.dto.response.ApiResponse;
import iuh.fit.todolistbackend.dto.response.ToDoResponse;
import iuh.fit.todolistbackend.entity.enums.SortBy;
import iuh.fit.todolistbackend.entity.enums.SortDirection;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import iuh.fit.todolistbackend.service.ToDoService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/toDos")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ToDoController {
    ToDoService toDoService;

    @PostMapping
    public ApiResponse<ToDoResponse> createToDo(@Valid @RequestBody ToDoRequest toDoRequest) {
        ToDoResponse toDoResponse = toDoService.createToDo(toDoRequest);
        return ApiResponse.<ToDoResponse>builder()
                .code(1000)
                .message("Create ToDo successfully")
                .result(toDoResponse)
                .build();
    }

//    @GetMapping
//    public ApiResponse<List<ToDoResponse>> getAllToDos(@RequestParam(required = false) String search, @RequestParam(required = false) ToDoStatus status) {
//        List<ToDoResponse> toDoResponses = toDoService.getAllToDos(search,status);
//        return ApiResponse.<List<ToDoResponse>>builder()
//                .code(1000)
//                .message("Get all ToDos successfully")
//                .result(toDoResponses)
//                .build();
//    }


    @PutMapping("/{id}")
    public ApiResponse<ToDoResponse> updateToDo(@PathVariable String id, @Valid @RequestBody ToDoUpdateRequest toDoUpdateRequest) {
        ToDoResponse toDoResponse = toDoService.updateToDo(id, toDoUpdateRequest);
        return ApiResponse.<ToDoResponse>builder()
                .code(1000)
                .message("Update ToDo successfully")
                .result(toDoResponse)
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteToDo(@PathVariable String id) {
        toDoService.deleteToDo(id);
        return ApiResponse.<Void>builder()
                .code(1000)
                .message("Delete ToDo successfully")
                .build();
    }

    @PatchMapping("/reorder")
    public ApiResponse<Void> reorder(@RequestBody List<ReorderRequest> reorderRequests) {
        toDoService.reorder(reorderRequests);
        return ApiResponse.<Void>builder()
                .code(1000)
                .message("Reorder ToDos successfully")
                .build();
    }

    @PatchMapping("/{id}/move")
    public ApiResponse<Void> moveTodo(
            @PathVariable String id,
            @RequestBody MoveTodoRequest request
    ) {
        toDoService.move(id, request);

        return ApiResponse.<Void>builder()
                .message("Move success")
                .build();
    }

    @GetMapping
    public ApiResponse<List<ToDoResponse>> getAll(
            @RequestParam(required = false) String search,

            @RequestParam(required = false)
            ToDoStatus status,

            @RequestParam(defaultValue = "POSITION")
            SortBy sortBy,

            @RequestParam(defaultValue = "ASC")
            SortDirection direction
    ) {

        return ApiResponse.<List<ToDoResponse>>builder()
                .result(
                        toDoService.getAll(
                                search,
                                status,
                                direction,
                                sortBy
                        )
                )
                .build();
    }
}
