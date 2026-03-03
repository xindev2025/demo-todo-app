package dev.xin.demo_todo_app.modules.user;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import dev.xin.demo_todo_app.modules.user.dto.UserRegistrationDTO;
import dev.xin.demo_todo_app.modules.user.dto.UserResponseDTO;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponseDTO toDto(User entity);

    @Mapping(target = "id", ignore = true)
    User toEntity(UserRegistrationDTO registrationDTO);
}
