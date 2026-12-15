package treinos.service.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateTaskRequestDTO(
        @NotBlank(message = "O titulo precisa ser inserido")
        @Size(max = 100, message = "O titulo excede o tamanho maximo")
        String title,

        @Size(max = 500, message = "A descrição excede o tamanho {max} caracteres")
        String subject,

        String completed
) {
}
