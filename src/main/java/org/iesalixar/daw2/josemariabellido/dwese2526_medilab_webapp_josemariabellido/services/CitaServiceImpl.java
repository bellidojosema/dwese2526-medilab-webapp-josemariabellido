package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;


import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaUpdateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.DuplicateResourceException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.ResourceNotFoundException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers.CitaMapper;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    /**
     * Obtiene una lista paginada de citas.
     */
    @Override
    public Page<CitaDTO> list(Pageable pageable) {
        return citaRepository.findAll(pageable)
                .map(CitaMapper::toDTO);
    }

    /**
     * Obtiene los datos de una cita para su edición.
     */
    @Override
    public CitaUpdateDTO getForEdit(Long id) {

        Cita cita = citaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("cita", "id", id)
                );

        return CitaMapper.toUpdateDTO(cita);
    }

    /**
     * Crea una nueva cita.
     */
    @Override
    public void create(CitaCreateDTO dto) {

        if (citaRepository.existsByCodigo(dto.getCodigo())) {
            throw new DuplicateResourceException("cita", "codigo", dto.getCodigo());
        }

        Cita cita = CitaMapper.toEntity(dto);
        citaRepository.save(cita);
    }

    /**
     * Actualiza una cita existente.
     */
    @Override
    public void update(CitaUpdateDTO dto) {

        if (citaRepository.existsByCodigoAndIdNot(dto.getCodigo(), dto.getId())) {
            throw new ResourceNotFoundException("cita", "codigo", dto.getCodigo());
        }

        Cita cita = citaRepository.findById(dto.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("cita", "id", dto.getId())
                );

        CitaMapper.copyToExistingEntity(dto, cita);
        citaRepository.save(cita);
    }

    /**
     * Elimina una cita por su identificador.
     */
    @Override
    public void delete(Long id) {

        if (!citaRepository.existsById(id)) {
            throw new ResourceNotFoundException("cita", "id", id);
        }

        citaRepository.deleteById(id);
    }

    /**
     * Obtiene el detalle completo de una cita.
     */
    @Override
    public CitaDetailDTO getDetail(Long id) {

        Cita cita = citaRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("cita", "id", id)
                );

        return CitaMapper.toDetailDTO(cita);
    }
}
