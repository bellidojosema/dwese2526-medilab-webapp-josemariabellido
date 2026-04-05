package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoUpdateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.exceptions.ResourceNotFoundException;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers.MedicoMapper;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.repositories.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MedicoServiceImpl implements MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public Page<MedicoDTO> list(Pageable pageable) {
        return medicoRepository.findAll(pageable)
                .map(MedicoMapper::toDTO);
    }

    @Override
    public MedicoUpdateDTO getForEdit(Long id) {
        Medico medico = medicoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("medico", "id", id)
                );
        return MedicoMapper.toUpdateDTO(medico);
    }

    @Override
    public void create(MedicoCreateDTO dto) {

        if (medicoRepository.existsByEmail(dto.getEmail())) {
            throw new ResourceNotFoundException("email", "email", dto.getEmail());
        }

        Medico medico = MedicoMapper.toEntity(dto);
        medicoRepository.save(medico);
    }

    @Override
    public void update(MedicoUpdateDTO dto) {

        if (medicoRepository.existsByEmailAndIdNot(dto.getEmail() ,dto.getId())) {
            throw new ResourceNotFoundException("medico", "email", dto.getEmail());
        }

        Medico medico = medicoRepository.findById(dto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("medico", "id", dto.getId())
                );

        MedicoMapper.copyToExistingEntity(dto, medico);
        medicoRepository.save(medico);
    }

    @Override
    public void delete(Long id) {
        if (!medicoRepository.existsById(id)) {
            throw new ResourceNotFoundException("medico", "id", id);
        }
        medicoRepository.deleteById(id);
    }

    @Override
    public MedicoDetailDTO getDetail(Long id) {

        Medico medico = medicoRepository.findByIdWithCitas(id)
                .orElseThrow(() -> new ResourceNotFoundException("medico", "id", id)
                );
        return MedicoMapper.toDetailDTO(medico);
    }
}
