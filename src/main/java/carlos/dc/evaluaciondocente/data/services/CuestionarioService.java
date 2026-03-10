package carlos.dc.evaluaciondocente.data.services;

import carlos.dc.evaluaciondocente.data.dtos.CuestionarioDTO;

import java.util.List;
import java.util.Optional;

public interface CuestionarioService {

    CuestionarioDTO save(CuestionarioDTO cuestionarioDTO);

    CuestionarioDTO update(CuestionarioDTO cuestionarioDTO, Long id);

    Optional<CuestionarioDTO> findById(Long id);

    List<CuestionarioDTO> findAll();

    void deleteById(Long id);
}
