package com.bancadigital.movimientos.dto;

import com.bancadigital.movimientos.entity.Movimiento;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MovimientoDTO {

    private Long idMovimiento;
    private String iban;
    private LocalDate fechaOperacion;
    private LocalDate fechaValor;
    private String tipo;
    private String categoria;
    private String descripcion;
    private BigDecimal importe;   // 👈 ahora BigDecimal

    public static MovimientoDTO fromEntity(Movimiento m) {
        MovimientoDTO dto = new MovimientoDTO();
        dto.setIdMovimiento(m.getId());
        dto.setIban(m.getCuenta().getIban());
        dto.setFechaOperacion(m.getFechaOperacion());
        dto.setFechaValor(m.getFechaValor());
        dto.setTipo(m.getTipo().name());
        dto.setCategoria(m.getCategoria());
        dto.setDescripcion(m.getDescripcion());
        dto.setImporte(m.getImporte());  // 👈 ahora tipos compatibles
        return dto;
    }
}

