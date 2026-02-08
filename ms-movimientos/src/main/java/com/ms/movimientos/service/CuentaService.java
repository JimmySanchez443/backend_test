package com.ms.movimientos.service;


import com.ms.movimientos.dto.CuentaDto;

public interface CuentaService {

    CuentaDto crearCuneta(CuentaDto cuentaDto);
    CuentaDto obtenerCuenta(Integer id);
    CuentaDto actualizarCuenta(CuentaDto cuentaDto);
    void eliminarCuenta(Integer id);

}
