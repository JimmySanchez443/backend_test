package com.ms.movimientos.service.impl;

import com.ms.movimientos.domain.Cuenta;
import com.ms.movimientos.domain.Movimiento;
import com.ms.movimientos.dto.CuentaEstadoDto;
import com.ms.movimientos.dto.EstadoCuentaResponseDto;
import com.ms.movimientos.dto.MovimientoReporteDto;
import com.ms.movimientos.exception.ResourceNotFoundException;
import com.ms.movimientos.repository.CuentaRepository;
import com.ms.movimientos.repository.MovimientoRepository;
import com.ms.movimientos.service.ReporteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ReporteServiceImpl implements ReporteService {

    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;
    private final ClientesClient clientesClient;


    @Override
    public EstadoCuentaResponseDto generarEstadoCuenta(Long clienteId, LocalDate fechaDesde, LocalDate fechaHasta) {

        if (fechaDesde == null || fechaHasta == null) {
            throw new IllegalArgumentException("Las fechas desde/hasta son obligatorias");
        }
        if (fechaDesde.isAfter(fechaHasta)) {
            throw new IllegalArgumentException("La fecha desde no puede ser mayor que fecha hasta");
        }
        clientesClient.validarClienteExiste(clienteId);

        List<Cuenta> cuentas = cuentaRepository.findByClienteId(clienteId);
        if (cuentas.isEmpty()) {
            throw new ResourceNotFoundException("No existen cuentas para el cliente id: " + clienteId);
        }

        LocalDateTime desde = fechaDesde.atStartOfDay();
        LocalDateTime hasta = fechaHasta.atTime(LocalTime.MAX);

        List<CuentaEstadoDto> cuentasEstado = new ArrayList<>();


        for (Cuenta c : cuentas) {
            List<Movimiento> movimientos = movimientoRepository
                    .findByCuentaIdAndFechaBetweenOrderByFechaAsc(c.getId(), desde, hasta);


            BigDecimal saldoDisponible;
            if (!movimientos.isEmpty()) {
                saldoDisponible = movimientos.get(movimientos.size() - 1).getSaldo();
            } else {
                saldoDisponible = movimientoRepository.findTopByCuentaIdOrderByFechaDescIdDesc(c.getId())
                        .map(Movimiento::getSaldo)
                        .orElse(c.getSaldoInicial());
            }

            List<MovimientoReporteDto> movDtos = movimientos.stream()
                    .map(m -> MovimientoReporteDto.builder()
                            .fecha(m.getFecha())
                            .tipoMovimiento(m.getTipoMovimiento().name())
                            .valor(m.getValor())
                            .saldo(m.getSaldo())
                            .build())
                    .toList();

            CuentaEstadoDto cuentaDto = CuentaEstadoDto.builder()
                    .cuentaId(c.getId())
                    .numeroCuenta(c.getNumeroCuenta())
                    .tipoCuenta(c.getTipoCuenta().name())
                    .saldoDisponible(saldoDisponible)
                    .movimientos(movDtos)
                    .build();

            cuentasEstado.add(cuentaDto);
        }

        return EstadoCuentaResponseDto.builder()
                .clienteId(clienteId)
                .fechaDesde(fechaDesde)
                .fechaHasta(fechaHasta)
                .cuentas(cuentasEstado)
                .build();
    }


}
