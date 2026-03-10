package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.data.dtos.DocenteDTO;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface DocenteService {

    DocenteDTO save(DocenteDTO docenteDTO);

    DocenteDTO update(DocenteDTO docenteDTO, Long id);

    Optional<DocenteDTO> findById(Long id);

    List<DocenteDTO> findAll();

    void deleteById(Long id);

    Page<DocenteDTO> findAll(Integer page, Integer pageSize);
}
