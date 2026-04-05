package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.services;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.CitaUpdateDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CitaService {

    Page<CitaDTO> list(Pageable pageable);

    CitaUpdateDTO getForEdit(Long id);

    void create(CitaCreateDTO dto);

    void update(CitaUpdateDTO dto);

    void delete(Long id);

    CitaDetailDTO getDetail(Long id);
}
