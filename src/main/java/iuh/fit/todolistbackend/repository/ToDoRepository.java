package iuh.fit.todolistbackend.repository;

import iuh.fit.todolistbackend.entity.ToDo;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ToDoRepository extends JpaRepository<ToDo, String> {

    @Query("""
        SELECT t FROM ToDo t
        WHERE (:search IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')))
        AND (:status IS NULL OR t.status = :status)
        ORDER BY t.createdAt DESC
        """)
    List<ToDo> search(@Param("search") String search, @Param("status") ToDoStatus status);
}
