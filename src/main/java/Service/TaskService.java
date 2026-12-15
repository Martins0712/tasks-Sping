package Service;

import task.service.api.Repository.TaskRepository;
import task.service.api.dtos.CreateTaskRequestDTO;
import task.service.api.dtos.TaskResponseDTO;
import task.service.api.dtos.UpdateTaskRequestDTO;
import task.service.api.model.TaskModel;

import java.time.Instant;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public List<TaskResponseDTO> findTasks(Boolean completed) {
        return repository.findByTaskCompleted(completed)
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .toList();
    }

    public TaskResponseDTO createTask(CreateTaskRequestDTO createTaskDTO){
        TaskModel task = TaskModel.builder()
                .title(createTaskDTO.title())
                .subject(createTaskDTO.subject())
                .completed(false)
                .createdAt(Instant.now())
                .build();

        TaskModel save = repository.save(task);
        return TaskResponseDTO.fromEntity(save);
    }

    public TaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO createTaskDto){
        TaskModel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrado"));

        if (createTaskDto.title() != null) task.setTitle(createTaskDto.title());
        if (createTaskDto.subject() != null) task.setSubject(createTaskDto.subject());
        if (createTaskDto.completed() != null) task.setCompleted(createTaskDto.completed());

        TaskModel save = repository.save(task);

        return TaskResponseDTO.fromEntity(save);

    }

    public void deleteTask(Long id){
        TaskModel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Id de tarefa não encontrado"));
        repository.deleteById(id);

    }

    public List<TaskResponseDTO> findAllTasks(){
        return repository.findAll()
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .toList();
    }

    public TaskResponseDTO findByIdTask(Long id){
        TaskModel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return TaskResponseDTO.fromEntity(task);
    }

}
