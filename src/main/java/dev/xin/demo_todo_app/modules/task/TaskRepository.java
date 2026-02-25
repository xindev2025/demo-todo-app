package dev.xin.demo_todo_app.modules.task;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {
    // Spring Data JPA provides save(), findById(), findAll(), deleteById(), etc.
    // automatically.
}
