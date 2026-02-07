package com.ms.cliente.dto;

import com.ms.cliente.domain.Persona;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDto {
    private Integer id;
    private PersonaDto personaId;
    @NotBlank(message = "Contraseña es obligatorio")
    private String contrasena;
    private Boolean estado;
}
