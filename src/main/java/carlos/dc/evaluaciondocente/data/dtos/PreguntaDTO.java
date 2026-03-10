package carlos.dc.evaluaciondocente.data.dtos;

public record PreguntaDTO(
        Long id,
        String textoPregunta,
        String opcionA,
        String opcionB,
        String opcionC,
        String opcionD,
        Integer puntajeMaximo) {
}
