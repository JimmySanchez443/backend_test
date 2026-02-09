package com.ms.movimientos.service.impl;

import com.ms.movimientos.domain.Cuenta;
import com.ms.movimientos.dto.CuentaDto;
import com.ms.movimientos.enums.TipoCuenta;
import com.ms.movimientos.exception.BusinessException;
import com.ms.movimientos.exception.ResourceNotFoundException;
import com.ms.movimientos.mapper.CuentaMapper;
import com.ms.movimientos.repository.CuentaRepository;
import com.ms.movimientos.service.CuentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.ThreadLocalRandom;

@Service
@RequiredArgsConstructor
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository cuentaRepository;
    private final CuentaMapper cuentaMapper;
    private final ClientesClient clientesClient;


    @Override
    public CuentaDto crearCuneta(CuentaDto cuentaDto) {
        System.out.println("entro aqui en valdiar cleinte");

        if (cuentaRepository.existsByNumeroCuenta(cuentaDto.getNumeroCuenta())) {
            throw new BusinessException("Ya existe una cuenta con ese número");
        }
        System.out.println("2");
        clientesClient.validarClienteExiste(cuentaDto.getClienteId());
        Cuenta cuenta = cuentaMapper.toEntity(cuentaDto);
        switch (cuentaDto.getTipoCuenta()){
            case AHORRO:
                cuenta.setTipoCuenta(TipoCuenta.AHORRO);
                break;
            case CORRIENTE:
                cuenta.setTipoCuenta(TipoCuenta.CORRIENTE);
                break;
        }
        cuenta.setEstado(Boolean.TRUE);
        cuenta.setNumeroCuenta(generarNumeroCuenta10());
        Cuenta saved = cuentaRepository.save(cuenta);
        return cuentaMapper.toDto(saved);
    }

    @Override
    public CuentaDto obtenerCuenta(Integer id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada"));
        return cuentaMapper.toDto(cuenta);
    }

    @Override
    public CuentaDto actualizarCuenta(CuentaDto cuentaDto) {
        Cuenta cuenta = cuentaRepository.findById(cuentaDto.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada"));

        clientesClient.validarClienteExiste(cuentaDto.getClienteId());

        if (cuentaDto.getNumeroCuenta() != null &&
                !cuentaDto.getNumeroCuenta().equals(cuenta.getNumeroCuenta()) &&
                cuentaRepository.existsByNumeroCuenta(cuentaDto.getNumeroCuenta())) {
            throw new BusinessException("Ya existe otra cuenta con ese número");
        }

        cuenta.setNumeroCuenta(generarNumeroCuenta10());
        switch (cuentaDto.getTipoCuenta()){
            case AHORRO:
                cuenta.setTipoCuenta(TipoCuenta.AHORRO);
                break;
            case CORRIENTE:
                cuenta.setTipoCuenta(TipoCuenta.CORRIENTE);
                break;
        }
        cuenta.setClienteId(cuentaDto.getClienteId());
        cuenta.setSaldoInicial(cuentaDto.getSaldoInicial());
        cuenta.setEstado(Boolean.TRUE);
        Cuenta saved = cuentaRepository.save(cuenta);
        return cuentaMapper.toDto(saved);
    }

    @Override
    public void eliminarCuenta(Integer id) {
        Cuenta cuenta = cuentaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada "));
        cuentaRepository.delete(cuenta);
    }

    public static String generarNumeroCuenta10() {
        long n = ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L);
        return String.valueOf(n);
    }

}
