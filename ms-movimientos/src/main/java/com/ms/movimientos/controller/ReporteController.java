package com.ms.movimientos.controller;


import com.ms.movimientos.dto.ApiResponse;
import com.ms.movimientos.dto.EstadoCuentaResponseDto;
import com.ms.movimientos.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/movimiento")
@RequiredArgsConstructor
public class ReporteController {

    private final ReporteService reporteService;

    @GetMapping
    public ResponseEntity<ApiResponse<EstadoCuentaResponseDto>> estadoCuenta(
            @RequestParam Long clienteId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta
    ) {
        EstadoCuentaResponseDto data = reporteService.generarEstadoCuenta(clienteId, desde, hasta);

        ApiResponse<EstadoCuentaResponseDto> res = ApiResponse.<EstadoCuentaResponseDto>builder()
                .exito(true)
                .mensaje("Reporte estado de cuenta")
                .datos(data)
                .build();

        return ResponseEntity.ok(res);
    }

}
