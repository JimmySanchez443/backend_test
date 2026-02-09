package com.ms.movimientos.mapper;

import com.ms.movimientos.domain.Cuenta;
import com.ms.movimientos.domain.Movimiento;
import com.ms.movimientos.dto.MovimientoDto;
import org.springframework.stereotype.Component;

@Component
public class MovimientoMapper {

    public MovimientoDto toDto(Movimiento entity) {
        if (entity == null) return null;

        MovimientoDto dto = new MovimientoDto();
        dto.setId(entity.getId());
        dto.setCuentaId(entity.getCuenta() != null ? entity.getCuenta().getId() : null);
        dto.setFecha(entity.getFecha());
        dto.setTipoMovimiento(entity.getTipoMovimiento());
        dto.setValor(entity.getValor());
        dto.setSaldo(entity.getSaldo());
        return dto;
    }


    public Movimiento toEntity(MovimientoDto dto) {
        if (dto == null) return null;

        Movimiento entity = new Movimiento();
        entity.setId(dto.getId());

        if (dto.getCuentaId() != null) {
            Cuenta cuenta = new Cuenta();
            cuenta.setId(dto.getCuentaId());
            entity.setCuenta(cuenta);
        }

        entity.setFecha(dto.getFecha());
        entity.setTipoMovimiento(dto.getTipoMovimiento());
        entity.setValor(dto.getValor());
        entity.setSaldo(dto.getSaldo());
        return entity;
    }

}
