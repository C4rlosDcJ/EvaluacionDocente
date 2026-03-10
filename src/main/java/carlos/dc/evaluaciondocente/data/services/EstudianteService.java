package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.data.dtos.EstudianteDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface EstudianteService {

    EstudianteDTO save(EstudianteDTO estudianteDTO);

    EstudianteDTO update(EstudianteDTO estudianteDTO, Long id);

    Optional<EstudianteDTO> findById(Long id);

    List<EstudianteDTO> findAll();

    void deleteById(Long id);

    Page<EstudianteDTO> findAll(Integer page, Integer pageSize);
}
