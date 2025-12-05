package com.bancadigital.movimientos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "movimientos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Movimiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Muchos movimientos pertenecen a una misma cuenta.
     * En la tabla la FK es "id_cuenta", NO "cuenta_id".
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cuenta", nullable = false)   // 👈 IMPORTANTE: id_cuenta
    private Cuenta cuenta;

    @Column(name = "fecha_operacion", nullable = false)
    private LocalDate fechaOperacion;

    @Column(name = "fecha_valor", nullable = false)
    private LocalDate fechaValor;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 10)
    private TipoMovimiento tipo;

    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;

    @Column(name = "descripcion", length = 255)
    private String descripcion;

    @Column(name = "importe", nullable = false, precision = 15, scale = 2)
    private BigDecimal importe;
}