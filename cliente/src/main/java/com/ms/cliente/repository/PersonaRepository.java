package com.ms.cliente.repository;

import com.ms.cliente.domain.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    Optional<Persona> findByIdentificacion(String identificacion);
}
