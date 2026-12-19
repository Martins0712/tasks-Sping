package task.service.api.Controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import task.service.api.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import task.service.api.dtos.CreateTaskRequestDTO;
import task.service.api.dtos.TaskResponseDTO;
import task.service.api.dtos.UpdateTaskRequestDTO;

import java.util.List;

@RestController
@RequestMapping(value = "/tasks")
public class TaskController {

    private TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> listTasks(
            @RequestParam(required = false) Boolean completed){

            if (completed != null) {
                return ResponseEntity.ok(taskService.findCompletedTasks(completed));
            }
        return ResponseEntity.ok(taskService.findAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> listByIdTasks(@PathVariable Long id){
        return ResponseEntity.ok(taskService.findByIdTask(id));
    }

    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody @Valid CreateTaskRequestDTO dto){

        TaskResponseDTO criated = taskService.createTask(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criated);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(
            @PathVariable Long id,
            @RequestBody @Valid UpdateTaskRequestDTO dto){

        TaskResponseDTO updated = taskService.updateTask(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<List<TaskResponseDTO>> deleteTask(@PathVariable Long id){
        List<TaskResponseDTO> remainingTasks = taskService.deleteTask(id);
        return ResponseEntity.ok(remainingTasks);
    }
}
