package iuh.fit.todolistbackend.service.impl;

import iuh.fit.todolistbackend.dto.request.MoveTodoRequest;
import iuh.fit.todolistbackend.dto.request.ReorderRequest;
import iuh.fit.todolistbackend.dto.request.ToDoRequest;
import iuh.fit.todolistbackend.dto.request.ToDoUpdateRequest;
import iuh.fit.todolistbackend.dto.response.ToDoResponse;
import iuh.fit.todolistbackend.entity.ToDo;
import iuh.fit.todolistbackend.entity.enums.SortBy;
import iuh.fit.todolistbackend.entity.enums.SortDirection;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import iuh.fit.todolistbackend.entity.specification.ToDoSpecification;
import iuh.fit.todolistbackend.exception.BadRequestException;
import iuh.fit.todolistbackend.exception.ResourceNotFoundException;
import iuh.fit.todolistbackend.mapper.ToDoMapper;
import iuh.fit.todolistbackend.repository.ToDoRepository;
import iuh.fit.todolistbackend.service.ToDoService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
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

    @Override
    @Transactional
    public void move(String id, MoveTodoRequest request) {

        ToDo todo = toDoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Todo not found"));

        ToDoStatus oldStatus = todo.getStatus();
        Integer oldPosition = todo.getPosition();

        ToDoStatus newStatus = request.targetStatus();
        Integer newPosition = request.targetPosition();

        Integer max = toDoRepository.findMaxPositionByStatus(newStatus);

        if(newPosition > max + 1){
            newPosition = max + 1;
        }

        // ===========================
        // MOVE SAME COLUMN
        // ===========================
        if (oldStatus == newStatus) {

            if (oldPosition.equals(newPosition))
                return;

            if (oldPosition < newPosition) {

                List<ToDo> todos = toDoRepository.findByStatusOrderByPosition(oldStatus);

                Integer finalNewPosition = newPosition;
                todos.stream()
                        .filter(t -> t.getPosition() > oldPosition &&
                                t.getPosition() <= finalNewPosition)
                        .forEach(t -> t.setPosition(t.getPosition() - 1));

            } else {

                List<ToDo> todos = toDoRepository.findByStatusOrderByPosition(oldStatus);

                Integer finalNewPosition1 = newPosition;
                todos.stream()
                        .filter(t -> t.getPosition() >= finalNewPosition1 &&
                                t.getPosition() < oldPosition)
                        .forEach(t -> t.setPosition(t.getPosition() + 1));
            }

            todo.setPosition(newPosition);

            toDoRepository.save(todo);

            return;
        }

        // ===========================
        // MOVE DIFFERENT COLUMN
        // ===========================

        List<ToDo> oldTodos = toDoRepository.findByStatusOrderByPosition(oldStatus);

        oldTodos.stream()
                .filter(t -> t.getPosition() > oldPosition)
                .forEach(t -> t.setPosition(t.getPosition() - 1));

        List<ToDo> newTodos = toDoRepository.findByStatusOrderByPosition(newStatus);

        Integer finalNewPosition2 = newPosition;
        newTodos.stream()
                .filter(t -> t.getPosition() >= finalNewPosition2)
                .forEach(t -> t.setPosition(t.getPosition() + 1));

        todo.setStatus(newStatus);
        todo.setPosition(newPosition);

        toDoRepository.save(todo);
    }

    @Override
    public List<ToDoResponse> getAll(
            String search,
            ToDoStatus status,
            SortDirection sortDirection,
            SortBy sortBy
    ) {

        Specification<ToDo> specification =
                Specification.where(ToDoSpecification.search(search))
                        .and(ToDoSpecification.status(status));

        Sort.Direction direction =
                sortDirection == SortDirection.ASC
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC;

        Sort sort = switch (sortBy) {

            case TITLE ->
                    Sort.by(direction, "title");

            case DUE_DATE ->
                    Sort.by(direction, "dueDate");

            case CREATED_AT ->
                    Sort.by(direction, "createdAt");

            case UPDATED_AT ->
                    Sort.by(direction, "updatedAt");

            case POSITION ->
                    Sort.by(direction, "position");
            case PRIORITY ->
                    Sort.unsorted();
        };

        List<ToDo> todos = toDoRepository.findAll(specification, sort);
        if (sortBy == SortBy.PRIORITY) {

            Comparator<ToDo> comparator =
                    Comparator.comparingInt(todo -> switch (todo.getPriority()) {
                        case HIGH -> 3;
                        case MEDIUM -> 2;
                        case LOW -> 1;
                    });

            if (sortDirection == SortDirection.ASC) {
                comparator = comparator.reversed();
            }

            todos = todos.stream()
                    .sorted(comparator)
                    .toList();
        }
        return todos.stream()
                .map(toDoMapper::toToDoResponse)
                .toList();
    }

}
