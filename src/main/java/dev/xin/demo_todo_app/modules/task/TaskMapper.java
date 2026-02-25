package dev.xin.demo_todo_app.modules.task;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import dev.xin.demo_todo_app.modules.task.dto.TaskRequestDTO;
import dev.xin.demo_todo_app.modules.task.dto.TaskResponseDTO;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    // Convert incoming DTO to Entity (for creating a new task)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Task toEntity(TaskRequestDTO requestDTO);

    // Convert Entity to outgoing DTO (for sending data back to the client)
    TaskResponseDTO toResponseDTO(Task task);

    // Update an existing Entity with data from a DTO (for PUT/PATCH requests)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updateEntityFromDTO(TaskRequestDTO requestDTO, @MappingTarget Task task);
}
