package com.ms.movimientos.repository;

import com.ms.movimientos.domain.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface MovimientoRepository  extends JpaRepository<Movimiento,Integer> {
    List<Movimiento> findByCuentaIdAndFechaBetweenOrderByFechaAsc(
            Integer cuentaId, LocalDateTime desde, LocalDateTime hasta
    );

    Optional<Movimiento> findTopByCuentaIdOrderByFechaDescIdDesc(Integer cuentaId);
}
