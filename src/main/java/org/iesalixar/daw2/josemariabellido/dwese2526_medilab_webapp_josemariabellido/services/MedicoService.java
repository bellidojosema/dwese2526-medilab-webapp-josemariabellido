package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MedicoService {

    Page<MedicoDTO> list(Pageable pageable);

    MedicoUpdateDTO getForEdit(Long id);

    void create(MedicoCreateDTO dto);

    void update(MedicoUpdateDTO dto);

    void delete(Long id);

    MedicoDetailDTO getDetail(Long id);
}
