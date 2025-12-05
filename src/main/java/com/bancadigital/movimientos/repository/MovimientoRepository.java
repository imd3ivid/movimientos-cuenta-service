package com.bancadigital.movimientos.repository;

import com.bancadigital.movimientos.entity.Cuenta;
import com.bancadigital.movimientos.entity.Movimiento;
import com.bancadigital.movimientos.entity.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

    @Query("""
        SELECT m FROM Movimiento m
        WHERE m.cuenta = :cuenta
          AND (:fechaDesde IS NULL OR m.fechaOperacion >= :fechaDesde)
          AND (:fechaHasta IS NULL OR m.fechaOperacion <= :fechaHasta)
          AND (:tipo IS NULL OR m.tipo = :tipo)
          AND (:categoria IS NULL OR m.categoria = :categoria)
        ORDER BY m.fechaOperacion DESC
    """)
    List<Movimiento> buscarMovimientosPorFiltros(
            @Param("cuenta") Cuenta cuenta,
            @Param("fechaDesde") LocalDate fechaDesde,
            @Param("fechaHasta") LocalDate fechaHasta,
            @Param("tipo") TipoMovimiento tipo,
            @Param("categoria") String categoria
    );
}

