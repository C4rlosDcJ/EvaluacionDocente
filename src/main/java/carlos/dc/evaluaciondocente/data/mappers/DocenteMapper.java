package carlos.dc.evaluaciondocente.data.mappers;

import carlos.dc.evaluaciondocente.data.dtos.DocenteDTO;
import carlos.dc.evaluaciondocente.data.entities.Docente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocenteMapper {

    @Mapping(target = "evaluaciones", ignore = true)
    Docente toEntity(DocenteDTO dto);

    DocenteDTO toDTO(Docente entity);

    List<DocenteDTO> toDTOList(List<Docente> entities);
}
