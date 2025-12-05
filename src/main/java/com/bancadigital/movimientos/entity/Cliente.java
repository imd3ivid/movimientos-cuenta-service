package com.bancadigital.movimientos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

/**
 * Entidad que representa a un cliente del banco.
 * Se mapea a la tabla "clientes".
 */

@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cliente {

    /**
     * Identificador único del cliente (PK).
     * Se genera automáticamente con IDENTITY (auto-increment).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre del cliente.
     */
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    /**
     * Apellidos del cliente.
     */
    @Column(name = "apellidos", length = 150)
    private String apellidos;

    /**
     * Documento identificativo (ej: NIF, DNI, etc.).
     * Lo marcamos como único para no tener duplicados.
     */
    @Column(name = "nif", length = 20, unique = true)
    private String nif;

    /**
     * Relación 1:N
     * Un cliente puede tener varias cuentas.
     *
     * "mappedBy = cliente" hace referencia al atributo "cliente"
     * que definiremos en la entidad Cuenta.
     */
    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<Cuenta> cuentas;
}