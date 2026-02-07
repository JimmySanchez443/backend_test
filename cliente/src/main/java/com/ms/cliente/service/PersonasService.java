package com.ms.cliente.service;

import com.ms.cliente.dto.PersonaDto;

public interface PersonasService {

    PersonaDto crearPersona(PersonaDto personaDto);
    PersonaDto editarPersona(PersonaDto personaDto);
    PersonaDto obtenerPersona(Integer id);
    void eliminarPersona(Integer id);


}
