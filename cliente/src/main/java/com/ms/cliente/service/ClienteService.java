package com.ms.cliente.service;

import com.ms.cliente.dto.ClienteDto;

public interface ClienteService {
    ClienteDto crearCliente(ClienteDto clienteDto);
    ClienteDto actualizarCliente(ClienteDto clienteDto);
    ClienteDto obtenerCliente(Integer id);
    void eliminarCliente(Integer id);
}
