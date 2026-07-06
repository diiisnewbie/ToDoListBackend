package iuh.fit.todolistbackend.entity.specification;

import iuh.fit.todolistbackend.entity.ToDo;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import org.springframework.data.jpa.domain.Specification;

public class ToDoSpecification {

    public static Specification<ToDo> search(String keyword) {
        return (root, query, cb) -> {

            if (keyword == null || keyword.isBlank()) {
                return cb.conjunction();
            }

            String value = "%" + keyword.toLowerCase() + "%";

            return cb.or(
                    cb.like(cb.lower(root.get("title")), value),
                    cb.like(cb.lower(root.get("description")), value)
            );
        };
    }

    public static Specification<ToDo> status(ToDoStatus status) {
        return (root, query, cb) -> {

            if (status == null) {
                return cb.conjunction();
            }

            return cb.equal(root.get("status"), status);
        };
    }
}