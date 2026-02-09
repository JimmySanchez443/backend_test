package com.ms.movimientos.repository;

import com.ms.movimientos.domain.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoRepository  extends JpaRepository<Movimiento,Integer> {
}
