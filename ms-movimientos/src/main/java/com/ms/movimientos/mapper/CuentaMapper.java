package com.ms.movimientos.mapper;

import com.ms.movimientos.domain.Cuenta;
import com.ms.movimientos.dto.CuentaDto;
import org.springframework.stereotype.Component;


@Component
public class CuentaMapper {

    public CuentaDto toDto(Cuenta entity) {
        if (entity == null) return null;

        CuentaDto dto = new CuentaDto();
        dto.setId(entity.getId());
        dto.setNumeroCuenta(entity.getNumeroCuenta());
        dto.setTipoCuenta(entity.getTipoCuenta());
        dto.setSaldoInicial(entity.getSaldoInicial());
        dto.setEstado(entity.getEstado());
        dto.setClienteId(entity.getClienteId());
        return dto;
    }

    public Cuenta toEntity(CuentaDto dto) {
        if (dto == null) return null;

        Cuenta entity = new Cuenta();
        entity.setId(dto.getId());
        entity.setNumeroCuenta(dto.getNumeroCuenta());
        entity.setTipoCuenta(dto.getTipoCuenta());
        entity.setSaldoInicial(dto.getSaldoInicial());
        entity.setEstado(dto.getEstado());
        entity.setClienteId(dto.getClienteId());
        return entity;
    }
}
