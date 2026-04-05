package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;

import java.util.List;

/**
 * Mapper entre la entidad {@link Cita} y sus distintos DTOs.
 * Implementación manual sin frameworks de mapeo.
 */
public class CitaMapper {

    // ------------------------------------
    // Entity -> DTO (listado)
    // ------------------------------------

    public static CitaDTO toDTO(Cita entity) {
        if (entity == null) return null;

        CitaDTO dto = new CitaDTO();
        dto.setId(entity.getId());
        dto.setCodigo(entity.getCodigo());
        dto.setFechaHora(entity.getFechaHora());
        dto.setTipoPrueba(entity.getTipoPrueba());
        dto.setEstadoCita(entity.getEstado());

        if (entity.getMedico() != null) {
            dto.setMedicoNombre(entity.getMedico().getNombre());
        }

        return dto;
    }

    public static List<CitaDTO> toDTOList(List<Cita> entities) {
        if (entities == null) return List.of();
        return entities.stream()
                .map(CitaMapper::toDTO)
                .toList();
    }

    // -----------------------------------------
    // Entity -> DTO (detalle)
    // -----------------------------------------

    public static CitaDetailDTO toDetailDTO(Cita entity) {
        if (entity == null) return null;

        CitaDetailDTO dto = new CitaDetailDTO();
        dto.setId(entity.getId());
        dto.setCodigo(entity.getCodigo());
        dto.setFechaHora(entity.getFechaHora());
        dto.setTipoPrueba(entity.getTipoPrueba());
        dto.setEstadoCita(entity.getEstado());

        if (entity.getMedico() != null) {
            dto.setMedico(MedicoMapper.toDTO(entity.getMedico()));
        }

        return dto;
    }

    // -----------------------------------------
    // Entity -> DTO (edición)
    // -----------------------------------------

    public static CitaUpdateDTO toUpdateDTO(Cita entity) {
        if (entity == null) return null;

        CitaUpdateDTO dto = new CitaUpdateDTO();
        dto.setId(entity.getId());
        dto.setCodigo(entity.getCodigo());
        dto.setFechaHora(entity.getFechaHora());
        dto.setTipoPrueba(entity.getTipoPrueba());
        dto.setEstadoCita(entity.getEstado());

        if (entity.getMedico() != null) {
            dto.setMedicoId(entity.getMedico().getId());
        }

        return dto;
    }

    // ----------------------------------------------------
    // DTO -> Entity
    // ----------------------------------------------------

    /**
     * Crea una nueva entidad {@link Cita} a partir de un {@link CitaCreateDTO}.
     * El ID se deja a null para que lo genere la base de datos.
     */
    public static Cita toEntity(CitaCreateDTO dto) {
        if (dto == null) return null;

        Cita entity = new Cita();
        entity.setCodigo(dto.getCodigo());
        entity.setFechaHora(dto.getFechaHora());
        entity.setTipoPrueba(dto.getTipoPrueba());
        entity.setEstado(dto.getEstadoCita());

        Medico medico = new Medico();
        medico.setId(dto.getMedicoId());
        entity.setMedico(medico);

        return entity;
    }

    /**
     * Crea una entidad {@link Cita} a partir de un {@link CitaUpdateDTO}.
     * Útil para updates por reemplazo completo.
     */
    public static Cita toEntity(CitaUpdateDTO dto) {
        if (dto == null) return null;

        Cita entity = new Cita();
        entity.setId(dto.getId());
        entity.setCodigo(dto.getCodigo());
        entity.setFechaHora(dto.getFechaHora());
        entity.setTipoPrueba(dto.getTipoPrueba());
        entity.setEstado(dto.getEstadoCita());

        Medico medico = new Medico();
        medico.setId(dto.getMedicoId());
        entity.setMedico(medico);

        return entity;
    }

    /**
     * Copia los campos editables desde un {@link CitaUpdateDTO}
     * a una entidad {@link Cita} ya existente.
     * Recomendado para mantener el contexto de persistencia JPA.
     */
    public static void copyToExistingEntity(CitaUpdateDTO dto, Cita entity) {
        if (dto == null || entity == null) return;

        entity.setCodigo(dto.getCodigo());
        entity.setFechaHora(dto.getFechaHora());
        entity.setTipoPrueba(dto.getTipoPrueba());
        entity.setEstado(dto.getEstadoCita());

        Medico medico = new Medico();
        medico.setId(dto.getMedicoId());
        entity.setMedico(medico);
    }
}
