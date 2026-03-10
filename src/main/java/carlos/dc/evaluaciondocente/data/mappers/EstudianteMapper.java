package carlos.dc.evaluaciondocente.data.mappers;

import carlos.dc.evaluaciondocente.data.dtos.EstudianteDTO;
import carlos.dc.evaluaciondocente.data.entities.Estudiante;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EstudianteMapper {

    @Mapping(target = "evaluaciones", ignore = true)
    Estudiante toEntity(EstudianteDTO dto);

    EstudianteDTO toDTO(Estudiante entity);

    List<EstudianteDTO> toDTOList(List<Estudiante> entities);
}
