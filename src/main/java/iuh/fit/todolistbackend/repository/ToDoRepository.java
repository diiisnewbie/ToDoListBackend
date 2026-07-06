package iuh.fit.todolistbackend.repository;

import iuh.fit.todolistbackend.entity.ToDo;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ToDoRepository extends JpaRepository<ToDo, String> , JpaSpecificationExecutor<ToDo> {

    @Query("""
            SELECT t FROM ToDo t
            WHERE (:search IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%', CAST(:search AS string), '%')))
            AND (:status IS NULL OR t.status = :status)
            ORDER BY t.position ASC
            """)
    List<ToDo> search(@Param("search") String search, @Param("status") ToDoStatus status);

    @Query("""
                SELECT COALESCE(MAX(t.position), 0)
                FROM ToDo t
                WHERE t.status = :status
            """)
    Integer findMaxPositionByStatus(ToDoStatus status);

    @Modifying
    @Query("""
            UPDATE ToDo t
            SET t.position = t.position - 1
            WHERE t.status = :status
            AND t.position > :position
            """)
    void decreasePosition(
            @Param("status") ToDoStatus status,
            @Param("position") Integer position
    );

    @Modifying
    @Query("""
            UPDATE ToDo t
            SET t.position = t.position + 1
            WHERE t.status = :status
            AND t.position >= :position
            """)
    void increasePosition(
            @Param("status") ToDoStatus status,
            @Param("position") Integer position
    );

    List<ToDo> findByStatusOrderByPosition(ToDoStatus status);
}
