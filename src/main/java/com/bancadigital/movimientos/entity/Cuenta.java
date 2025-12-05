package com.bancadigital.movimientos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * Entidad que representa una cuenta bancaria.
 * Se mapea a la tabla "cuentas" de la BBDD banco_demo.
 */
@Entity
@Table(name = "cuentas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * IBAN de la cuenta.
     */
    @Column(name = "iban", nullable = false, unique = true, length = 34)
    private String iban;

    /**
     * Saldo actual de la cuenta.
     * En la tabla se llama "saldo_actual".
     */
    @Column(name = "saldo_actual", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoActual;

    /**
     * Estado de la cuenta: ACTIVA / BLOQUEADA / CANCELADA.
     */
    @Column(name = "estado", nullable = false, length = 20)
    private String estado;

    /**
     * Muchas cuentas pertenecen a un cliente.
     * La FK en la tabla es "id_cliente".
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente cliente;

    /**
     * Una cuenta tiene muchos movimientos.
     * La FK está en "movimientos.id_cuenta".
     */
    @OneToMany(mappedBy = "cuenta", fetch = FetchType.LAZY)
    private List<Movimiento> movimientos;
}