package dev.xin.demo_todo_app.modules.user;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    // Basic CRUD (save, findById, delete) is already included
    Optional<User> findByEmail(String email);
}
