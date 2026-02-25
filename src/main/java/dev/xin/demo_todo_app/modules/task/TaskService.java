package dev.xin.demo_todo_app.modules.task;

import org.springframework.stereotype.Service;

import dev.xin.demo_todo_app.modules.task.dto.TaskRequestDTO;
import dev.xin.demo_todo_app.modules.task.dto.TaskResponseDTO;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Transactional
    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        log.info("Creating a new task: {}", requestDTO.getTitle());

        Task task = taskMapper.toEntity(requestDTO);
        Task savedTask = taskRepository.save(task);

        return taskMapper.toResponseDTO(savedTask);
    }
}
