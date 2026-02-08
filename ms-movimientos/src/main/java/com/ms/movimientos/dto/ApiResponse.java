package com.ms.movimientos.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {
    private boolean exito;
    private String mensaje;
    private T datos;
}
