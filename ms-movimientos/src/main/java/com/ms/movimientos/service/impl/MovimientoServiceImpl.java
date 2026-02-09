package com.ms.movimientos.service.impl;

import com.ms.movimientos.domain.Cuenta;
import com.ms.movimientos.domain.Movimiento;
import com.ms.movimientos.dto.MovimientoDto;
import com.ms.movimientos.enums.TipoMovimiento;
import com.ms.movimientos.exception.BusinessException;
import com.ms.movimientos.exception.ResourceNotFoundException;
import com.ms.movimientos.exception.SaldoNoDisponibleException;
import com.ms.movimientos.mapper.MovimientoMapper;
import com.ms.movimientos.repository.CuentaRepository;
import com.ms.movimientos.repository.MovimientoRepository;
import com.ms.movimientos.service.MovimientoService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements MovimientoService {

    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;
    private final MovimientoMapper movimientoMapper;


    @Transactional
    @Override
    public MovimientoDto crearUnMovimiento(MovimientoDto movimientoDto) {

        Cuenta cuenta = cuentaRepository.findById(movimientoDto.getCuentaId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cuenta no encontrada "));

        if (Boolean.FALSE.equals(cuenta.getEstado())) {
            throw new BusinessException("La cuenta está inactiva");
        }

        BigDecimal valor = movimientoDto.getValor();
        if (valor == null || valor.compareTo(BigDecimal.ZERO) == 0) {
            throw new BusinessException("El valor del movimiento no puede ser cero");
        }

        BigDecimal saldoBase = cuenta.getSaldoInicial();
        BigDecimal nuevoSaldo = saldoBase.add(valor);

        if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("entro");
            throw new SaldoNoDisponibleException("Saldo no disponible");
        }

        Movimiento mov = new Movimiento();
        mov.setCuenta(cuenta);
        mov.setFecha(LocalDateTime.now());
        mov.setTipoMovimiento(valor.signum() >= 0 ? TipoMovimiento.DEPOSITO : TipoMovimiento.RETIRO);
        mov.setValor(valor);
        mov.setSaldo(nuevoSaldo);

        Movimiento guardado = movimientoRepository.save(mov);

        cuenta.setSaldoInicial(nuevoSaldo);
        cuentaRepository.save(cuenta);

        return movimientoMapper.toDto(guardado);

    }
}
