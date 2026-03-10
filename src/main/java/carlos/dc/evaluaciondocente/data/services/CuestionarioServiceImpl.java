package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.common.NotFoundElementException;
import carlos.dc.evaluaciondocente.data.dtos.CuestionarioDTO;
import carlos.dc.evaluaciondocente.data.entities.Cuestionario;
import carlos.dc.evaluaciondocente.data.entities.Pregunta;
import carlos.dc.evaluaciondocente.data.mappers.CuestionarioMapper;
import carlos.dc.evaluaciondocente.data.repositories.CuestionarioRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Log4j2
public class CuestionarioServiceImpl implements CuestionarioService {

    @Autowired
    private CuestionarioRepository cuestionarioRepository;

    @Autowired
    private CuestionarioMapper cuestionarioMapper;

    @Override
    public CuestionarioDTO save(CuestionarioDTO cuestionarioDTO) {
        log.info("Guardando nuevo cuestionario: {}", cuestionarioDTO.titulo());
        Cuestionario cuestionario = cuestionarioMapper.toEntity(cuestionarioDTO);

        // Mapear preguntas manualmente y establecer la relación bidireccional
        if (cuestionarioDTO.preguntas() != null) {
            List<Pregunta> preguntas = cuestionarioDTO.preguntas().stream()
                    .map(cuestionarioMapper::preguntaDTOToEntity)
                    .collect(Collectors.toList());
            preguntas.forEach(p -> p.setCuestionario(cuestionario));
            cuestionario.setPreguntas(preguntas);
        }

        Cuestionario saved = cuestionarioRepository.save(cuestionario);
        return cuestionarioMapper.toDTO(saved);
    }

    @Override
    public CuestionarioDTO update(CuestionarioDTO cuestionarioDTO, Long id) {
        log.info("Actualizando cuestionario con id: {}", id);
        Cuestionario cuestionario = cuestionarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Cuestionario no encontrado con id: " + id));

        cuestionario.setTitulo(cuestionarioDTO.titulo());
        cuestionario.setDescripcion(cuestionarioDTO.descripcion());

        // Actualizar preguntas
        if (cuestionarioDTO.preguntas() != null) {
            cuestionario.getPreguntas().clear();
            List<Pregunta> preguntas = cuestionarioDTO.preguntas().stream()
                    .map(cuestionarioMapper::preguntaDTOToEntity)
                    .collect(Collectors.toList());
            preguntas.forEach(p -> p.setCuestionario(cuestionario));
            cuestionario.getPreguntas().addAll(preguntas);
        }

        Cuestionario updated = cuestionarioRepository.save(cuestionario);
        return cuestionarioMapper.toDTO(updated);
    }

    @Override
    public Optional<CuestionarioDTO> findById(Long id) {
        log.info("Buscando cuestionario con id: {}", id);
        return cuestionarioRepository.findById(id).map(cuestionarioMapper::toDTO);
    }

    @Override
    public List<CuestionarioDTO> findAll() {
        log.info("Obteniendo todos los cuestionarios");
        return cuestionarioMapper.toDTOList(cuestionarioRepository.findAll());
    }

    @Override
    public void deleteById(Long id) {
        log.info("Eliminando cuestionario con id: {}", id);
        Cuestionario cuestionario = cuestionarioRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Cuestionario no encontrado con id: " + id));
        cuestionarioRepository.delete(cuestionario);
    }
}
