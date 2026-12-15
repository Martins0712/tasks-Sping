package treinos.service.api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import treinos.service.api.dtos.TaskResponseDTO;
import treinos.service.api.model.Task;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByTaskCompleted(boolean completed);
}

public List<TaskResponseDTO>findTasks(boolean completed){

    List<Task> filteredTasks = repository.findByTask(completed);

    return filteredTasks.stream()
            .map(TaskResponseDTO::fromEntity)
            .toList();
}
