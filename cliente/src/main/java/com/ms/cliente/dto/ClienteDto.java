package com.ms.cliente.dto;

import com.ms.cliente.domain.Persona;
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
    private Persona personaId;
    private String contrasena;
    private Boolean estado;


}
