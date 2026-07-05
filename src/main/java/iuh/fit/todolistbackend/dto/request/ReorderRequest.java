package iuh.fit.todolistbackend.dto.request;

public record ReorderRequest(
    String id,
    Integer position
) {}