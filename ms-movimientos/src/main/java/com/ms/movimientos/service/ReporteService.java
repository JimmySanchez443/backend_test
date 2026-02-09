package com.ms.movimientos.service;

import com.ms.movimientos.dto.EstadoCuentaResponseDto;

import java.time.LocalDate;

public interface  ReporteService {
    EstadoCuentaResponseDto generarEstadoCuenta(Long clienteId, LocalDate fechaDesde, LocalDate fechaHasta);

}
