package com.ms.cliente.mapper;

import com.ms.cliente.domain.Persona;
import com.ms.cliente.dto.PersonaDto;
import org.springframework.stereotype.Component;

@Component
public class PersonaMapper {

    public PersonaDto toDto(Persona entity) {
        if (entity == null) return null;

        PersonaDto dto = new PersonaDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setGenero(entity.getGenero());
        dto.setEdad(entity.getEdad());
        dto.setIdentificacion(entity.getIdentificacion());
        dto.setDireccion(entity.getDireccion());
        dto.setTelefono(entity.getTelefono());
        return dto;
    }

    public Persona toEntity(PersonaDto dto) {
        if (dto == null) return null;

        Persona entity = new Persona();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setGenero(dto.getGenero());
        entity.setEdad(dto.getEdad());
        entity.setIdentificacion(dto.getIdentificacion());
        entity.setDireccion(dto.getDireccion());
        entity.setTelefono(dto.getTelefono());
        return entity;
    }

    public void updateEntityFromDto(PersonaDto dto, Persona entity) {
        if (dto == null || entity == null) return;
        entity.setNombre(dto.getNombre());
        entity.setGenero(dto.getGenero());
        entity.setEdad(dto.getEdad());
        entity.setIdentificacion(dto.getIdentificacion());
        entity.setDireccion(dto.getDireccion());
        entity.setTelefono(dto.getTelefono());
    }

}
