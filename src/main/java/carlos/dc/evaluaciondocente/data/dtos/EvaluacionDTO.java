package carlos.dc.evaluaciondocente.data.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public record EvaluacionDTO(
                Long id,
                @NotNull(message = "El estudiante es obligatorio") Long estudianteId,
                @NotNull(message = "El docente es obligatorio") Long docenteId,
                @NotNull(message = "El cuestionario es obligatorio") Long cuestionarioId,
                @NotNull(message = "El puntaje de la pregunta 1 es obligatorio") @Min(0) @Max(10) Integer puntajePregunta1,
                @NotNull(message = "El puntaje de la pregunta 2 es obligatorio") @Min(0) @Max(10) Integer puntajePregunta2,
                @NotNull(message = "El puntaje de la pregunta 3 es obligatorio") @Min(0) @Max(10) Integer puntajePregunta3,
                @Size(max = 1000) String comentarioGeneral,
                Double puntajeFinal,
                LocalDateTime fechaEvaluacion) {
}
