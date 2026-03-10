package carlos.dc.evaluaciondocente.data.mappers;

import carlos.dc.evaluaciondocente.data.dtos.EvaluacionDTO;
import carlos.dc.evaluaciondocente.data.entities.Evaluacion;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EvaluacionMapper {

    @Mapping(source = "estudiante.id", target = "estudianteId")
    @Mapping(source = "docente.id", target = "docenteId")
    @Mapping(source = "cuestionario.id", target = "cuestionarioId")
    EvaluacionDTO toDTO(Evaluacion entity);

    List<EvaluacionDTO> toDTOList(List<Evaluacion> entities);
}
