package com.ms.movimientos.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstadoCuentaResponseDto {
    private Long clienteId;
    private LocalDate fechaDesde;
    private LocalDate fechaHasta;
    private List<CuentaEstadoDto> cuentas;
}
