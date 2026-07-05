package iuh.fit.todolistbackend.service.impl;

import iuh.fit.todolistbackend.dto.request.ReorderRequest;
import iuh.fit.todolistbackend.dto.request.ToDoRequest;
import iuh.fit.todolistbackend.dto.request.ToDoUpdateRequest;
import iuh.fit.todolistbackend.dto.response.ToDoResponse;
import iuh.fit.todolistbackend.entity.ToDo;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import iuh.fit.todolistbackend.exception.BadRequestException;
import iuh.fit.todolistbackend.exception.ResourceNotFoundException;
import iuh.fit.todolistbackend.mapper.ToDoMapper;
import iuh.fit.todolistbackend.repository.ToDoRepository;
import iuh.fit.todolistbackend.service.ToDoService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ToDoServiceImpl implements ToDoService {
    final ToDoRepository toDoRepository;
    ToDoMapper toDoMapper;

    @Override
    @Transactional
    public ToDoResponse createToDo(ToDoRequest toDoRequest) {
        Integer maxPosition = toDoRepository.findMaxPositionByStatus(ToDoStatus.TODO);
        ToDo toDo = toDoMapper.toToDo(toDoRequest);
        toDo.setPosition(maxPosition + 1);
        return toDoMapper.toToDoResponse(toDoRepository.save(toDo));
    }

    @Override
    @Transactional
    public ToDoResponse updateToDo(String id, ToDoUpdateRequest toDoUpdateRequest) {
        ToDo toDo = toDoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ToDo not found with id: " + id));

        toDoMapper.updateToDoFromRequest(toDo, toDoUpdateRequest);
        Integer maxPosition = toDoRepository.findMaxPositionByStatus(toDoUpdateRequest.status());
        if(toDo.getStatus() != toDoUpdateRequest.status()) {
            toDo.setPosition(maxPosition + 1);
        }
        System.out.println(toDo.getPriority());
        return toDoMapper.toToDoResponse(toDoRepository.save(toDo));
    }

    @Override
    @Transactional
    public void deleteToDo(String id) {
        ToDo toDo = toDoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ToDo not found with id: " + id));

        toDoRepository.delete(toDo);
    }

    @Override
    public List<ToDoResponse> getAllToDos(String search, ToDoStatus status) {
        List<ToDo> todos = toDoRepository.search(search, status);
        System.out.println("todos: " + todos);
        return todos.stream().map(toDoMapper::toToDoResponse).toList();
    }

    @Transactional
    public void reorder(List<ReorderRequest> requests) {
        for (ReorderRequest request : requests) {
            ToDo todo = toDoRepository.findById(request.id())
                    .orElseThrow(() -> new ResourceNotFoundException("ToDo not found with id: " + request.id()));

            todo.setPosition(request.position());
        }
    }
}
