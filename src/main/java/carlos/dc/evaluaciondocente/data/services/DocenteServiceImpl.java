package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.common.NotFoundElementException;
import carlos.dc.evaluaciondocente.data.dtos.DocenteDTO;
import carlos.dc.evaluaciondocente.data.entities.Docente;
import carlos.dc.evaluaciondocente.data.mappers.DocenteMapper;
import carlos.dc.evaluaciondocente.data.repositories.DocenteRepository;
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
public class DocenteServiceImpl implements DocenteService {

    @Autowired
    private DocenteRepository docenteRepository;

    @Autowired
    private DocenteMapper docenteMapper;

    @Override
    public DocenteDTO save(DocenteDTO docenteDTO) {
        log.info("Guardando nuevo docente: {}", docenteDTO.nombre());
        Docente docente = docenteMapper.toEntity(docenteDTO);
        Docente saved = docenteRepository.save(docente);
        return docenteMapper.toDTO(saved);
    }

    @Override
    public DocenteDTO update(DocenteDTO docenteDTO, Long id) {
        log.info("Actualizando docente con id: {}", id);
        Docente docente = docenteRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Docente no encontrado con id: " + id));

        docente.setNombre(docenteDTO.nombre());
        docente.setApellido(docenteDTO.apellido());
        docente.setNumeroEmpleado(docenteDTO.numeroEmpleado());
        docente.setMateria(docenteDTO.materia());

        Docente updated = docenteRepository.save(docente);
        return docenteMapper.toDTO(updated);
    }

    @Override
    public Optional<DocenteDTO> findById(Long id) {
        log.info("Buscando docente con id: {}", id);
        return docenteRepository.findById(id).map(docenteMapper::toDTO);
    }

    @Override
    public List<DocenteDTO> findAll() {
        log.info("Obteniendo todos los docentes");
        return docenteMapper.toDTOList(docenteRepository.findAll());
    }

    @Override
    public void deleteById(Long id) {
        log.info("Eliminando docente con id: {}", id);
        Docente docente = docenteRepository.findById(id)
                .orElseThrow(() -> new NotFoundElementException("Docente no encontrado con id: " + id));
        docenteRepository.delete(docente);
    }

    @Override
    public Page<DocenteDTO> findAll(Integer page, Integer pageSize) {
        log.info("Obteniendo docentes paginados - página: {}, tamaño: {}", page, pageSize);
        PageRequest pageRequest = PageRequest.of(page, pageSize, Sort.by(Sort.Direction.ASC, "nombre"));
        return docenteRepository.findAll(pageRequest).map(docenteMapper::toDTO);
    }
}
