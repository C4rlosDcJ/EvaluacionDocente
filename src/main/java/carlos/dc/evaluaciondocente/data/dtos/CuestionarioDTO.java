package carlos.dc.evaluaciondocente.data.dtos;

import java.util.List;

public record CuestionarioDTO(
        Long id,
        String titulo,
        String descripcion,
        List<PreguntaDTO> preguntas) {
}
