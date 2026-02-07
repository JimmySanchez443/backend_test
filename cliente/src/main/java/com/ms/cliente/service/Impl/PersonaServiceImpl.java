package com.ms.cliente.service.Impl;

import com.ms.cliente.domain.Persona;
import com.ms.cliente.dto.PersonaDto;
import com.ms.cliente.exception.ResourceNotFoundException;
import com.ms.cliente.mapper.PersonaMapper;
import com.ms.cliente.repository.PersonaRepository;
import com.ms.cliente.service.PersonasService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PersonaServiceImpl implements PersonasService {

    private final PersonaRepository personaRepository;
    private final PersonaMapper personaMapper;


    @Override
    @Transactional
    public PersonaDto crearPersona(PersonaDto personaDto) {
        Persona persona = personaMapper.toEntity(personaDto);
        persona.setId(null);
        Persona save = personaRepository.save(persona);
        return personaMapper.toDto(save);
    }

    @Override
    @Transactional
    public PersonaDto editarPersona(PersonaDto personaDto) {
        Persona persona = personaRepository
                .findById(personaDto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Persona no Encontrada"));
        personaMapper.updateEntityFromDto(personaDto,persona);
        Persona saved = personaRepository.save(persona);
        return personaMapper.toDto(saved);
    }

    @Override
    public PersonaDto obtenerPersona(Integer id) {
        Persona persona = personaRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Persona no Encontrada"));
        return personaMapper.toDto(persona);
    }

    @Override
    public void eliminarPersona(Integer id) {
        Persona persona = personaRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Persona no Encontrada"));
        personaRepository.delete(persona);
    }


}
