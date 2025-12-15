package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;

import java.util.List;

public class CitaMapper {

    // --------------------- DTO básico ---------------------
    public static CitaDTO toDTO(Cita entity) {
        if (entity == null) return null;

        CitaDTO dto = new CitaDTO();
        dto.setIdCita(entity.getIdCita());
        dto.setCodigo(entity.getCodigo());
        dto.setFechaHora(entity.getFechaHora());
        dto.setTipoPrueba(entity.getTipoPrueba());

        Medico medico = entity.getMedico();
        if (medico != null) {
            dto.setMedicoId(medico.getIdUsuario());
            dto.setMedicoNombreCompleto(medico.getNombre() + " " + medico.getApellidos());
        }

        return dto;
    }

    public static List<CitaDTO> toDTOList(List<Cita> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(CitaMapper::toDTO).toList();
    }

    // --------------------- DTO detalle ---------------------
    public static CitaDetailDTO toDetailDTO(Cita entity) {
        if (entity == null) return null;

        CitaDetailDTO dto = new CitaDetailDTO();
        dto.setIdCita(entity.getIdCita());
        dto.setCodigo(entity.getCodigo());
        dto.setFechaHora(entity.getFechaHora());
        dto.setTipoPrueba(entity.getTipoPrueba());

        Medico medico = entity.getMedico();
        if (medico != null) {
            dto.setMedicoId(medico.getIdUsuario());
            dto.setMedicoNombre(medico.getNombre());
            dto.setMedicoApellidos(medico.getApellidos());
        }

        return dto;
    }

    // --------------------- DTO creación ---------------------
    public static Cita toEntity(CitaCreateDTO dto, Medico medico) {
        if (dto == null) return null;

        Cita entity = new Cita();
        entity.setCodigo(dto.getCodigo());
        entity.setFechaHora(dto.getFechaHora());
        entity.setTipoPrueba(dto.getTipoPrueba());
        entity.setMedico(medico); // establecemos la relación ManyToOne

        return entity;
    }

    // --------------------- DTO actualización ---------------------
    public static CitaUpdateDTO toUpdateDTO(Cita entity) {
        if (entity == null) return null;

        CitaUpdateDTO dto = new CitaUpdateDTO();
        dto.setIdCita(entity.getIdCita());
        dto.setCodigo(entity.getCodigo());
        dto.setFechaHora(entity.getFechaHora());
        dto.setTipoPrueba(entity.getTipoPrueba());

        Medico medico = entity.getMedico();
        if (medico != null) {
            dto.setMedicoId(medico.getIdUsuario());
        }

        return dto;
    }

    public static void copyToExistingEntity(CitaUpdateDTO dto, Cita entity, Medico medico) {
        if (dto == null || entity == null) return;

        entity.setCodigo(dto.getCodigo());
        entity.setFechaHora(dto.getFechaHora());
        entity.setTipoPrueba(dto.getTipoPrueba());
        entity.setMedico(medico); // actualizamos la relación ManyToOne
    }

    public static Cita toEntity(CitaUpdateDTO dto, Medico medico) {
        if (dto == null) return null;

        Cita entity = new Cita();
        entity.setIdCita(dto.getIdCita());
        entity.setCodigo(dto.getCodigo());
        entity.setFechaHora(dto.getFechaHora());
        entity.setTipoPrueba(dto.getTipoPrueba());
        entity.setMedico(medico);

        return entity;
    }
}
