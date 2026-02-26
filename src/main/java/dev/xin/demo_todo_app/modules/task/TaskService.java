package dev.xin.demo_todo_app.modules.task;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import dev.xin.demo_todo_app.common.error_handler.ResourceNotFoundException;
import dev.xin.demo_todo_app.modules.task.dto.TaskRequestDTO;
import dev.xin.demo_todo_app.modules.task.dto.TaskResponseDTO;
import dev.xin.demo_todo_app.modules.task.dto.TaskSummaryDTO;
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

    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getAllTask() {
        log.info("Getting all tasks");
        // for better performance add pagination
        // add filters
        return taskRepository.findAll().stream().map(taskMapper::toResponseDTO).toList();
    }

    // optimized query for find all
    @Transactional(readOnly = true)
    public Page<TaskSummaryDTO> getAllTasks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        return taskRepository.findAllTaskSumaries(pageable);
    }

    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(UUID id) {
        log.info("Get task by id : {}", id);

        return taskRepository.findById(id).map(taskMapper::toResponseDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Task with ID " + id + " not found"));
    }

    @Transactional
    public TaskResponseDTO updateTask(UUID id, TaskRequestDTO taskRequest) {
        log.info("Updating task");
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        taskMapper.updateEntityFromDTO(taskRequest, existingTask);
        Task updatedTask = taskRepository.save(existingTask);

        return taskMapper.toResponseDTO(updatedTask);
    }

    @Transactional
    public void deleteTask(UUID id) {

        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException("Task with ID " + id + " not found");
        }

        taskRepository.deleteById(id);
        log.info("task deleted: {}", id);
    }
}
