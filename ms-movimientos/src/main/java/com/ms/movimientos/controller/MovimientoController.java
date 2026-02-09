package com.ms.movimientos.controller;

import com.ms.movimientos.dto.ApiResponse;
import com.ms.movimientos.dto.MovimientoDto;
import com.ms.movimientos.service.MovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movimiento")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService movimientoService;

    @PostMapping
    ResponseEntity<ApiResponse<MovimientoDto>> crearMovimiento(@RequestBody MovimientoDto movimientoDto){
        MovimientoDto res = movimientoService.crearUnMovimiento(movimientoDto);
        ApiResponse<MovimientoDto> resul = ApiResponse.<MovimientoDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Movimiento Creado")
                .datos(res)
                .build();
        return ResponseEntity.ok(resul);
    }


}
