package task.service.api.dtos;

import task.service.api.model.TaskModel;

import java.time.Instant;

public record TaskResponseDTO(

    Long id,
    String title,
    String subject,
    Boolean completed,
    Instant createdAt

) {
    public static TaskResponseDTO fromEntity(TaskModel task){
        return new TaskResponseDTO(task.getId(), task.getTitle(), task.getSubject(), task.getCompleted(), task.getCreatedAt());
    }
}
