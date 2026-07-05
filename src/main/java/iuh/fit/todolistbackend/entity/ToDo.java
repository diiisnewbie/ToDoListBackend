package iuh.fit.todolistbackend.entity;

import iuh.fit.todolistbackend.entity.enums.PriorityEnum;
import iuh.fit.todolistbackend.entity.enums.ToDoStatus;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Builder
@Getter
@Setter
@Entity
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "todos")
@EntityListeners(AuditingEntityListener.class)
public class ToDo {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;
    @Column(name = "title", nullable = false)
    String title;
    String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    ToDoStatus status = ToDoStatus.TODO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    PriorityEnum priority = PriorityEnum.MEDIUM;

    @Column(name = "due_date", nullable = true)
    Date dueDate;

    //Vị trí của task trong danh sách
    @Column(name = "position")
    Integer position;

    //Ngày tạo task
    @CreatedDate
    @Column(name = "created_at")
    Date createdAt;

    //Ngày cập nhật task
    @LastModifiedDate
    @Column(name = "updated_at")
    Date updatedAt;
}
