package com.bancadigital.movimientos.servicio;

import com.bancadigital.movimientos.dto.MovimientoDTO;
import com.bancadigital.movimientos.entity.TipoMovimiento;

import java.time.LocalDate;
import java.util.List;

/**
 * Servicio que contiene la lógica de negocio para
 * consultar movimientos de una cuenta por IBAN y filtros.
 */
public interface MovimientoService {

    /**
     * Obtiene la lista de movimientos de una cuenta (por IBAN),
     * aplicando los filtros opcionales.
     *
     * @param iban        IBAN de la cuenta a consultar.
     * @param fechaDesde  Fecha mínima de la operación (inclusive). Puede ser null.
     * @param fechaHasta  Fecha máxima de la operación (inclusive). Puede ser null.
     * @param tipo        Tipo de movimiento (DEBITO o CREDITO). Puede ser null.
     * @param categoria   Categoría exacta (NOMINA, RECIBO...). Puede ser null.
     *
     * @return Lista de MovimientoDTO con los movimientos encontrados.
     *
     * @throws com.bancadigital.movimientos.exception.CuentaNoEncontradaException
     *         si la cuenta no existe.
     */
    List<MovimientoDTO> obtenerMovimientosPorIban(
            String iban,
            LocalDate fechaDesde,
            LocalDate fechaHasta,
            TipoMovimiento tipo,
            String categoria
    );
}
