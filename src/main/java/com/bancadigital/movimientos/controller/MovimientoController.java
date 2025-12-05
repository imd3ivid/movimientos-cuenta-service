package com.bancadigital.movimientos.controller;

import com.bancadigital.movimientos.dto.MovimientoDTO;
import com.bancadigital.movimientos.entity.TipoMovimiento;
import com.bancadigital.movimientos.servicio.MovimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST que expone el endpoint:
 *
 *   GET /api/cuentas/{iban}/movimientos
 *
 * Permite filtrar por:
 *   - fechaDesde (yyyy-MM-dd)
 *   - fechaHasta (yyyy-MM-dd)
 *   - tipo (DEBITO / CREDITO)
 *   - categoria (texto exacto)
 */
@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor // Lombok: crea un constructor con los campos final
public class MovimientoController {

    // Inyectamos el servicio de movimientos
    private final MovimientoService movimientoService;

    /**
     * Endpoint principal de la historia de usuario.
     *
     * Ejemplos:
     *   GET /api/cuentas/ES9820385778983000760236/movimientos
     *   GET /api/cuentas/ES9820385778983000760236/movimientos?fechaDesde=2025-11-25&fechaHasta=2025-11-30
     *   GET /api/cuentas/ES9820385778983000760236/movimientos?tipo=DEBITO
     *   GET /api/cuentas/ES9820385778983000760236/movimientos?categoria=NOMINA
     */
    @GetMapping("/{iban}/movimientos")
    public ResponseEntity<?> obtenerMovimientos(
            @PathVariable String iban,
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta,
            @RequestParam(required = false) String tipo,
            @RequestParam(required = false) String categoria
    ) {

        // ----- 1) Parseo y validación básica de fechas -----

        LocalDate fechaDesdeParsed = null;
        LocalDate fechaHastaParsed = null;

        try {
            if (fechaDesde != null && !fechaDesde.isBlank()) {
                // LocalDate.parse usa por defecto el formato ISO: yyyy-MM-dd
                fechaDesdeParsed = LocalDate.parse(fechaDesde);
            }
            if (fechaHasta != null && !fechaHasta.isBlank()) {
                fechaHastaParsed = LocalDate.parse(fechaHasta);
            }
        } catch (DateTimeParseException ex) {
            // Si el formato de la fecha es incorrecto devolvemos 400
            return ResponseEntity.badRequest().body(
                    Map.of("mensaje", "Formato de fecha inválido. Usa yyyy-MM-dd")
            );
        }

        // ----- 2) Parseo del tipo de movimiento (DEBITO / CREDITO) -----

        TipoMovimiento tipoEnum = null;
        if (tipo != null && !tipo.isBlank()) {
            try {
                // Pasamos a mayúsculas por si el cliente envía "debito" / "credito"
                tipoEnum = TipoMovimiento.valueOf(tipo.toUpperCase());
            } catch (IllegalArgumentException ex) {
                // Si no es un valor válido devolvemos 400
                return ResponseEntity.badRequest().body(
                        Map.of("mensaje", "El parámetro 'tipo' debe ser DEBITO o CREDITO")
                );
            }
        }

        // ----- 3) Llamar al servicio para obtener los movimientos -----

        List<MovimientoDTO> movimientos = movimientoService.obtenerMovimientosPorIban(
                iban,
                fechaDesdeParsed,
                fechaHastaParsed,
                tipoEnum,
                categoria
        );

        // 200 OK con la lista de movimientos como JSON
        return ResponseEntity.ok(movimientos);
    }
}
