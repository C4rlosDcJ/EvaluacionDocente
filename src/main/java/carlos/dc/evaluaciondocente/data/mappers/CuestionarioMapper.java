package carlos.dc.evaluaciondocente.data.mappers;

import carlos.dc.evaluaciondocente.data.dtos.CuestionarioDTO;
import carlos.dc.evaluaciondocente.data.dtos.PreguntaDTO;
import carlos.dc.evaluaciondocente.data.entities.Cuestionario;
import carlos.dc.evaluaciondocente.data.entities.Pregunta;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CuestionarioMapper {

    @Mapping(target = "preguntas", ignore = true)
    Cuestionario toEntity(CuestionarioDTO dto);

    CuestionarioDTO toDTO(Cuestionario entity);

    List<CuestionarioDTO> toDTOList(List<Cuestionario> entities);

    @Mapping(target = "cuestionario", ignore = true)
    Pregunta preguntaDTOToEntity(PreguntaDTO dto);

    PreguntaDTO preguntaToDTO(Pregunta entity);
}
