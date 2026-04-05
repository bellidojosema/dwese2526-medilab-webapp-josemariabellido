package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers;

import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.*;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Cita;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.Medico;

import java.util.List;

/**
 * Mapper para convertir entre entidades {@link Medico} y sus DTOs.
 * Implementación manual sin frameworks de mapeo.
 */
public class MedicoMapper {

    // ----------------------------------------------------------
    // Entity -> DTO (listado básico)
    // ----------------------------------------------------------

    /**
     * Convierte una entidad {@link Medico} a un {@link MedicoDTO}.
     */
    public static MedicoDTO toDTO(Medico entity) {
        if (entity == null) return null;

        MedicoDTO dto = new MedicoDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellidos(entity.getApellidos());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setActivo(entity.isActivo());

        dto.setDni(entity.getDni());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setDireccion(entity.getDireccion());
        dto.setLocalidad(entity.getLocalidad());
        dto.setProvincia(entity.getProvincia());

        return dto;
    }

    /**
     * Convierte una lista de entidades {@link Medico} a una lista de {@link MedicoDTO}.
     */
    public static List<MedicoDTO> toDTOList(List<Medico> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(MedicoMapper::toDTO).toList();
    }

    // ----------------------------------------------------------
    // Entity -> DTO (detalle completo)
    // ----------------------------------------------------------

    /**
     * Convierte un {@link Medico} a {@link MedicoDetailDTO}, incluyendo sus citas.
     */
    public static MedicoDetailDTO toDetailDTO(Medico entity) {
        if (entity == null) return null;

        MedicoDetailDTO dto = new MedicoDetailDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellidos(entity.getApellidos());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setActivo(entity.isActivo());
        dto.setDni(entity.getDni());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setDireccion(entity.getDireccion());
        dto.setLocalidad(entity.getLocalidad());
        dto.setProvincia(entity.getProvincia());
        dto.setCitas(toCitaList(entity.getCitas()));

        return dto;
    }

    // ----------------------------------------------------------
    // Citas (Entity -> DTO)
    // ----------------------------------------------------------

    private static CitaDTO toCitaDTO(Cita c) {
        if (c == null) return null;

        CitaDTO dto = new CitaDTO();
        dto.setId(c.getId());
        dto.setCodigo(c.getCodigo());
        dto.setFechaHora(c.getFechaHora());
        dto.setEstadoCita(c.getEstado());
        dto.setTipoPrueba(c.getTipoPrueba());

        return dto;
    }

    /**
     * Convierte una lista de {@link Cita} a una lista de {@link CitaDTO}.
     */
    public static List<CitaDTO> toCitaList(List<Cita> citas) {
        if (citas == null) return List.of();
        return citas.stream().map(MedicoMapper::toCitaDTO).toList();
    }

    // ----------------------------------------------------------
    // DTO -> DTO (update form)
    // ----------------------------------------------------------

    /**
     * Convierte un {@link Medico} a un {@link MedicoUpdateDTO}.
     */
    public static MedicoUpdateDTO toUpdateDTO(Medico entity) {
        if (entity == null) return null;

        MedicoUpdateDTO dto = new MedicoUpdateDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setApellidos(entity.getApellidos());
        dto.setEmail(entity.getEmail());
        dto.setContrasena(entity.getContrasena());
        dto.setTelefono(entity.getTelefono());
        dto.setActivo(entity.isActivo());
        dto.setDni(entity.getDni());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setDireccion(entity.getDireccion());
        dto.setLocalidad(entity.getLocalidad());
        dto.setProvincia(entity.getProvincia());

        return dto;
    }

    // ----------------------------------------------------------
    // DTO -> Entity (create / update)
    // ----------------------------------------------------------

    /**
     * Crea una nueva entidad {@link Medico} desde un {@link MedicoCreateDTO}.
     */
    public static Medico toEntity(MedicoCreateDTO dto) {
        if (dto == null) return null;

        Medico entity = new Medico();
        entity.setNombre(dto.getNombre());
        entity.setApellidos(dto.getApellidos());
        entity.setEmail(dto.getEmail());
        entity.setContrasena(dto.getContrasena());
        entity.setTelefono(dto.getTelefono());
        entity.setActivo(dto.isActivo());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setDireccion(dto.getDireccion());
        entity.setLocalidad(dto.getLocalidad());
        entity.setProvincia(dto.getProvincia());

        return entity;
    }

    /**
     * Convierte un {@link MedicoUpdateDTO} en una entidad nueva.
     * Usar solo si haces update por reemplazo completo.
     */
    public static Medico toEntity(MedicoUpdateDTO dto) {
        if (dto == null) return null;

        Medico entity = new Medico();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setApellidos(dto.getApellidos());
        entity.setEmail(dto.getEmail());
        entity.setContrasena(dto.getContrasena());
        entity.setTelefono(dto.getTelefono());
        entity.setActivo(dto.isActivo());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setDireccion(dto.getDireccion());
        entity.setLocalidad(dto.getLocalidad());
        entity.setProvincia(dto.getProvincia());

        return entity;
    }

    /**
     * Copia los datos modificables de un DTO de actualización a una entidad existente.
     */
    public static void copyToExistingEntity(MedicoUpdateDTO dto, Medico entity) {
        if (dto == null || entity == null) return;

        entity.setNombre(dto.getNombre());
        entity.setApellidos(dto.getApellidos());
        entity.setEmail(dto.getEmail());
        entity.setContrasena(dto.getContrasena());
        entity.setTelefono(dto.getTelefono());
        entity.setActivo(dto.isActivo());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setDireccion(dto.getDireccion());
        entity.setLocalidad(dto.getLocalidad());
        entity.setProvincia(dto.getProvincia());
    }
}
