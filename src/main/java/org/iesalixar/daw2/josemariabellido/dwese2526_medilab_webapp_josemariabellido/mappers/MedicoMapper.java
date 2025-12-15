package org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.mappers;


import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoCreateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoDetailDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.dtos.MedicoUpdateDTO;
import org.iesalixar.daw2.josemariabellido.dwese2526_medilab_webapp_josemariabellido.entities.*;

import java.util.List;

public class MedicoMapper {

    // --------------------- DTO básico ---------------------
    public static MedicoDTO toDTO(Medico entity) {
        if (entity == null) return null;

        MedicoDTO dto = new MedicoDTO();
        dto.setIdUsuario(entity.getIdUsuario());
        dto.setNombre(entity.getNombre());
        dto.setApellidos(entity.getApellidos());
        dto.setEmail(entity.getEmail());
        dto.setActivo(entity.getActivo());
        dto.setTelefono(entity.getTelefono());

        return dto;
    }

    public static List<MedicoDTO> toDTOList(List<Medico> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(MedicoMapper::toDTO).toList();
    }

    // --------------------- DTO detalle ---------------------
    public static MedicoDetailDTO toDetailDTO(Medico entity) {
        if (entity == null) return null;

        MedicoDetailDTO dto = new MedicoDetailDTO();
        dto.setIdUsuario(entity.getIdUsuario());
        dto.setNombre(entity.getNombre());
        dto.setApellidos(entity.getApellidos());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setActivo(entity.getActivo());
        dto.setDni(entity.getDni());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setDireccion(entity.getDireccion());
        dto.setLocalidad(entity.getLocalidad());
        dto.setProvincia(entity.getProvincia());
        return dto;
    }

    // --------------------- DTO creación ---------------------
    public static Medico toEntity(MedicoCreateDTO dto) {
        if (dto == null) return null;

        Medico entity = new Medico();
        entity.setNombre(dto.getNombre());
        entity.setApellidos(dto.getApellidos());
        entity.setEmail(dto.getEmail());
        entity.setContrasena(dto.getContrasena());
        entity.setTelefono(dto.getTelefono());
        entity.setActivo(dto.getActivo());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setDireccion(dto.getDireccion());
        entity.setLocalidad(dto.getLocalidad());
        entity.setProvincia(dto.getProvincia());

        return entity;
    }

    // --------------------- DTO actualización ---------------------
    public static MedicoUpdateDTO toUpdateDTO(Medico entity) {
        if (entity == null) return null;

        MedicoUpdateDTO dto = new MedicoUpdateDTO();
        dto.setIdUsuario(entity.getIdUsuario());
        dto.setNombre(entity.getNombre());
        dto.setApellidos(entity.getApellidos());
        dto.setEmail(entity.getEmail());
        dto.setTelefono(entity.getTelefono());
        dto.setActivo(entity.getActivo());
        dto.setDni(entity.getDni());
        dto.setFechaNacimiento(entity.getFechaNacimiento());
        dto.setDireccion(entity.getDireccion());
        dto.setLocalidad(entity.getLocalidad());
        dto.setProvincia(entity.getProvincia());
        return dto;
    }

    public static Medico toEntity(MedicoUpdateDTO dto) {
        if (dto == null) return null;

        Medico entity = new Medico();
        entity.setIdUsuario(dto.getIdUsuario());
        entity.setNombre(dto.getNombre());
        entity.setApellidos(dto.getApellidos());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        entity.setActivo(dto.getActivo());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setDireccion(dto.getDireccion());
        entity.setLocalidad(dto.getLocalidad());
        entity.setProvincia(dto.getProvincia());
        return entity;
    }

    public static void copyToExistingEntity(MedicoUpdateDTO dto, Medico entity) {
        if (dto == null || entity == null) return;

        entity.setNombre(dto.getNombre());
        entity.setApellidos(dto.getApellidos());
        entity.setEmail(dto.getEmail());
        entity.setTelefono(dto.getTelefono());
        entity.setActivo(dto.getActivo());
        entity.setDni(dto.getDni());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setDireccion(dto.getDireccion());
        entity.setLocalidad(dto.getLocalidad());
        entity.setProvincia(dto.getProvincia());

        // No tocar entity.setIdUsuario(...) ni entity.setContrasena(...) aquí
    }
}