package carlos.dc.evaluaciondocente.data.dtos;

import java.time.LocalDateTime;

public record EvaluacionDTO(
        Long id,
        Long estudianteId,
        Long docenteId,
        Long cuestionarioId,
        Integer puntajePregunta1,
        Integer puntajePregunta2,
        Integer puntajePregunta3,
        String comentarioGeneral,
        Double puntajeFinal,
        LocalDateTime fechaEvaluacion) {
}
