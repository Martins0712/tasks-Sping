package treinos.service.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import treinos.service.api.model.Task;

import java.time.Instant;

public record TaskResponseDTO(

    Long id,
    String title,
    String subject,
    Boolean completed,
    Instant createdAt

) {
    public static TaskResponseDTO fromEntity(Task task){
        return new TaskResponseDTO(task.getId(), task.getTitle(), task.getSubject(), task.getCompleted(), task.getCreatedAt());
    }
}
