package com.ms.movimientos.controller;

import com.ms.movimientos.dto.ApiResponse;
import com.ms.movimientos.dto.CuentaDto;
import com.ms.movimientos.service.CuentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cuenta")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService cuentaService;

    @PostMapping
    public ResponseEntity<ApiResponse<CuentaDto>> crearCuenta(@RequestBody CuentaDto cuentaDto){
        CuentaDto resul = cuentaService
                .crearCuneta(cuentaDto);
        ApiResponse<CuentaDto> res = ApiResponse.   <CuentaDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Cuenta creada")
                .datos(resul)
                .build();
        return ResponseEntity.ok(res);
    }

    @PutMapping
    public ResponseEntity<ApiResponse<CuentaDto>> actualizarCuenta(@RequestBody CuentaDto cuentaDto){
        CuentaDto resul = cuentaService
                .actualizarCuenta(cuentaDto);
        ApiResponse<CuentaDto> res = ApiResponse.<CuentaDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Cuenta Actualizada")
                .datos(resul)
                .build();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CuentaDto>> obtenerCuenta(@PathVariable Integer  id){
        CuentaDto resul = cuentaService
                .obtenerCuenta(id);
        ApiResponse<CuentaDto> res = ApiResponse.<CuentaDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Exito")
                .datos(resul)
                .build();
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> eliminarCuenta(@PathVariable Integer id){
        cuentaService.eliminarCuenta(id);
        ApiResponse<Object> res = ApiResponse.<Object>builder()
                .exito(Boolean.TRUE)
                .mensaje("Objeto Eliminado")
                .datos(null)
                .build();
        return  ResponseEntity.ok(res);
    }
}
