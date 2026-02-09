package com.ms.movimientos.dto;


import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CuentaEstadoDto {
    private Integer cuentaId;
    private String numeroCuenta;
    private String tipoCuenta;
    private BigDecimal saldoDisponible;
    private List<MovimientoReporteDto> movimientos;
}
