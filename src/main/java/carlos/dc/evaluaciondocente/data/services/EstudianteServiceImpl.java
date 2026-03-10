package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.common.NotFoundElementException;
import carlos.dc.evaluaciondocente.data.dtos.EstudianteDTO;
import carlos.dc.evaluaciondocente.data.entities.Estudiante;
import carlos.dc.evaluaciondocente.data.mappers.EstudianteMapper;
import carlos.dc.evaluaciondocente.data.repositories.EstudianteRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Log4j2
public class EstudianteServiceImpl implements EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private EstudianteMapper estudianteMapper;

    @Override
    public EstudianteDTO save(EstudianteDTO estudianteDTO) {
        log.info("Guardando nuevo estudiante: {}", estudianteDTO.nombre());
        Estudiante estudiante = estudianteMapper.toEntity(estudianteDTO);
        Estudiante saved = estudianteRepository.save(estudiante);
        return estudianteMapper.toDTO(saved);
    }

    @Override
    public EstudianteDTO update(EstudianteDTO estudianteDTO, Long id) {
        log.info("Actualizando estudiante con id: {}", id);
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Estudiante no encontrado con id: " + id));

        estudiante.setNombre(estudianteDTO.nombre());
        estudiante.setApellido(estudianteDTO.apellido());
        estudiante.setMatricula(estudianteDTO.matricula());
        estudiante.setEmail(estudianteDTO.email());

        Estudiante updated = estudianteRepository.save(estudiante);
        return estudianteMapper.toDTO(updated);
    }

    @Override
    public Optional<EstudianteDTO> findById(Long id) {
        log.info("Buscando estudiante con id: {}", id);
        return estudianteRepository.findById(id).map(estudianteMapper::toDTO);
    }

    @Override
    public List<EstudianteDTO> findAll() {
        log.info("Obteniendo todos los estudiantes");
        return estudianteMapper.toDTOList(estudianteRepository.findAll());
    }

    @Override
    public void deleteById(Long id) {
        log.info("Eliminando estudiante con id: {}", id);
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Estudiante no encontrado con id: " + id));
        estudianteRepository.delete(estudiante);
    }

    @Override
    public Page<EstudianteDTO> findAll(Integer page, Integer pageSize) {
        log.info("Obteniendo estudiantes paginados - página: {}, tamaño: {}", page, pageSize);
        PageRequest pageRequest = PageRequest.of(page, pageSize, Sort.by(Sort.Direction.ASC, "nombre"));
        return estudianteRepository.findAll(pageRequest).map(estudianteMapper::toDTO);
    }
}
