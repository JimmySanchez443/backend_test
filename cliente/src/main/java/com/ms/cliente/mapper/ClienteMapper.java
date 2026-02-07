package com.ms.cliente.mapper;


import com.ms.cliente.domain.Cliente;
import com.ms.cliente.dto.ClienteDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClienteMapper {

    private final PersonaMapper personaMapper;

    public ClienteDto toDto(Cliente entity) {
        if (entity == null) return null;
        ClienteDto dto = new ClienteDto();
        dto.setId(entity.getId());
        dto.setEstado(entity.getEstado());
        dto.setContrasena(null);
        if (entity.getPersonaId() != null) {
            dto.setPersonaId(personaMapper.toDto(entity.getPersonaId()));
        }
        return dto;
    }

    public Cliente toEntity(ClienteDto dto) {
        if (dto == null) return null;

        Cliente entity = new Cliente();
        entity.setId(dto.getId());
        entity.setContrasena(dto.getContrasena());
        return entity;
    }



}
