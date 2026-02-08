package com.ms.cliente.service.Impl;

import com.ms.cliente.domain.Cliente;
import com.ms.cliente.domain.Persona;
import com.ms.cliente.dto.ClienteDto;
import com.ms.cliente.exception.ResourceNotFoundException;
import com.ms.cliente.mapper.ClienteMapper;
import com.ms.cliente.mapper.PersonaMapper;
import com.ms.cliente.repository.ClienteRepository;
import com.ms.cliente.repository.PersonaRepository;
import com.ms.cliente.service.ClienteService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService {

    private final PersonaRepository personaRepository;
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final PersonaMapper personaMapper;

    @Override
    @Transactional
    public ClienteDto crearCliente(ClienteDto clienteDto) {

        String identificacion = clienteDto.getPersonaId().getIdentificacion();

        Persona persona = personaRepository.findByIdentificacion(identificacion)
                .orElseGet(() -> {
                    Persona nueva = personaMapper.toEntity(clienteDto.getPersonaId());
                    nueva.setId(null);
                    return personaRepository.save(nueva);
                });

        Cliente cliente = clienteMapper
                .toEntity(clienteDto);

        cliente.setId(null);
        cliente.setPersonaId(persona);
        cliente.setEstado(Boolean.TRUE);
        Cliente save = clienteRepository.save(cliente);
        return clienteMapper.toDto(save);
    }

    @Override
    @Transactional
    public ClienteDto actualizarCliente(ClienteDto clienteDto) {

        Cliente clienteExistente = clienteRepository.findById(clienteDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        String identificacion = clienteDto.getPersonaId().getIdentificacion();
        Persona persona = personaRepository.findByIdentificacion(identificacion)
                .orElseGet(() -> {
                    Persona nueva = personaMapper.toEntity(clienteDto.getPersonaId());
                    nueva.setId(null);
                    return personaRepository.save(nueva);
                });
        if (clienteExistente.getPersonaId() != null
                && persona.getId().equals(clienteExistente.getPersonaId().getId())) {
            Persona p = clienteExistente.getPersonaId();
            p.setNombre(clienteDto.getPersonaId().getNombre());
            p.setGenero(clienteDto.getPersonaId().getGenero());
            p.setEdad(clienteDto.getPersonaId().getEdad());
            p.setDireccion(clienteDto.getPersonaId().getDireccion());
            p.setTelefono(clienteDto.getPersonaId().getTelefono());
            persona = personaRepository.save(p);
        }
        clienteExistente.setPersonaId(persona);
        if (clienteDto.getContrasena() != null && !clienteDto.getContrasena().isBlank()) {
            clienteExistente.setContrasena(clienteDto.getContrasena());
        }
        clienteExistente.setEstado(Boolean.TRUE);


        Cliente save = clienteRepository.save(clienteExistente);
        return clienteMapper.toDto(save);
    }


    @Override
    public ClienteDto obtenerCliente(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        System.out.println("id " + cliente);
        return clienteMapper.toDto(cliente);    }

    @Override
    @Transactional
    public void eliminarCliente(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
        clienteRepository.delete(cliente);
    }
}
