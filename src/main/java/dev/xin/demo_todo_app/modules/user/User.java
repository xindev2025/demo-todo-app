package dev.xin.demo_todo_app.modules.user;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "profiles", schema = "public")
@Getter
@Setter
public class User {
    @Id
    private UUID id;
    private String email;
    private String fullName;
    private String avatarUrl;
}
