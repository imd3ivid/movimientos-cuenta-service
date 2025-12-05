package com.bancadigital.movimientos.repository;

import com.bancadigital.movimientos.entity.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio JPA para la entidad Cuenta.
 *
 * Al extender de JpaRepository<Cuenta, Long> heredamos muchos métodos:
 *  - findById, findAll, save, deleteById, etc.
 */
@Repository
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    /**
     * Busca una cuenta por su IBAN.
     *
     * El nombre del método sigue la convención de Spring Data:
     *   findBy + NombreDelCampo
     * En este caso, el campo es "iban" de la entidad Cuenta.
     *
     * Spring genera la consulta automáticamente:
     *   SELECT c FROM Cuenta c WHERE c.iban = :iban
     */
    Optional<Cuenta> findByIban(String iban);
}
