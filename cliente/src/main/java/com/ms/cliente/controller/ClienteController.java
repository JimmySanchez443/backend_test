package com.ms.cliente.controller;

import com.ms.cliente.dto.ApiResponse;
import com.ms.cliente.dto.ClienteDto;
import com.ms.cliente.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ApiResponse<ClienteDto>> crearCliente(@RequestBody ClienteDto clienteDto){
        ClienteDto resul = clienteService.crearCliente(clienteDto);
        ApiResponse<ClienteDto> res = ApiResponse.<ClienteDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("Cliente Creado con exito")
                .datos(resul)
                .build();
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClienteDto>> obtenerCliente(@PathVariable Integer id){
        ClienteDto clienteDto = clienteService
                .obtenerCliente(id);
        ApiResponse<ClienteDto> res =   ApiResponse.<ClienteDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("exito")
                .datos(clienteDto)
                .build();
        return ResponseEntity.ok(res);
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<ClienteDto>> actualizarCliente(@RequestBody ClienteDto clienteDto){
        ClienteDto resul = clienteService
                .actualizarCliente(clienteDto);
        ApiResponse<ClienteDto> res =   ApiResponse.<ClienteDto>builder()
                .exito(Boolean.TRUE)
                .mensaje("exito")
                .datos(resul)
                .build();
        return ResponseEntity.ok(res);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Object>> eliminarCliente(@PathVariable Integer id){
        clienteService.eliminarCliente(id);
        ApiResponse<Object> res =   ApiResponse.<Object>builder()
                .exito(Boolean.TRUE)
                .mensaje("exito")
                .datos(null)
                .build();
        return ResponseEntity.ok(res);
    }




}
