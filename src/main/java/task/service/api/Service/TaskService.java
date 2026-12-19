package task.service.api.Service;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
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

    public List<TaskResponseDTO> findCompletedTasks(Boolean completed) {
        return repository.findByCompleted(completed)
                .stream()
                .map(TaskResponseDTO::fromEntity)
                .toList();
    }

    public TaskResponseDTO findByIdTask(Long id){
        TaskModel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        return TaskResponseDTO.fromEntity(task);
    }


    public List<TaskResponseDTO> findAllTasks(){
        return repository.findAll()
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

    public TaskResponseDTO updateTask(Long id, UpdateTaskRequestDTO updateTaskDTO){
        TaskModel task = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrado"));

        if (updateTaskDTO.title() != null) task.setTitle(updateTaskDTO.title());
        if (updateTaskDTO.subject() != null) task.setSubject(updateTaskDTO.subject());
        if (updateTaskDTO.completed() != null) task.setCompleted(updateTaskDTO.completed());

        TaskModel save = repository.save(task);

       return TaskResponseDTO.fromEntity(save);
    }

    public List<TaskResponseDTO> deleteTask(Long id){
        if (!repository.existsById(id))
            throw new RuntimeException("Id de tarefa não encontrado");
        repository.deleteById(id);
        return findAllTasks();
    }

}
