package dev.xin.demo_todo_app.modules.task;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import dev.xin.demo_todo_app.modules.task.dto.TaskResponseDTO;
import dev.xin.demo_todo_app.modules.task.dto.TaskSummaryDTO;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    // Spring Data JPA provides save(), findById(), findAll(), deleteById(), etc.
    // automatically.

    // Returns a Page of the DTO directly
    @Query("SELECT new dev.xin.demo_todo_app.modules.task.dto.TaskSummaryDTO(t.id, t.title) FROM Task t")
    Page<TaskSummaryDTO> findAllTaskSumaries(Pageable pageable);
}
