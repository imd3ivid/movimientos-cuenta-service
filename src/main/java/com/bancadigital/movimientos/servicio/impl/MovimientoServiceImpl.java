package com.bancadigital.movimientos.servicio.impl;

import com.bancadigital.movimientos.dto.MovimientoDTO;
import com.bancadigital.movimientos.entity.Cuenta;
import com.bancadigital.movimientos.entity.Movimiento;
import com.bancadigital.movimientos.entity.TipoMovimiento;
import com.bancadigital.movimientos.exception.CuentaNoEncontradaException;
import com.bancadigital.movimientos.repository.CuentaRepository;
import com.bancadigital.movimientos.repository.MovimientoRepository;
import com.bancadigital.movimientos.servicio.MovimientoService;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovimientoServiceImpl implements MovimientoService {

    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;

    @Override
    public List<MovimientoDTO> obtenerMovimientosPorIban(
            String iban,
            LocalDate fechaDesde,
            LocalDate fechaHasta,
            TipoMovimiento tipo,
            String categoria
    ) {

        // 1) Buscar cuenta
        Cuenta cuenta = cuentaRepository.findByIban(iban)
                .orElseThrow(() -> new CuentaNoEncontradaException(iban));

        // 2) Buscar movimientos filtrados
        List<Movimiento> movimientos = movimientoRepository.buscarMovimientosPorFiltros(
                cuenta,
                fechaDesde,
                fechaHasta,
                tipo,
                categoria
        );

        // 3) Convertir a DTO
        List<MovimientoDTO> movimientosDTO = movimientos.stream()
                .map(MovimientoDTO::fromEntity)
                .collect(Collectors.toList());

        // 4) Guardar JSON en carpeta C:\TRABAJO\tareaJson
        guardarJsonEnFichero(movimientosDTO, iban);

        return movimientosDTO;
    }

    // ============================
    // MÉTODO NUEVO PARA GUARDAR JSON
    // ============================
    private void guardarJsonEnFichero(List<MovimientoDTO> movimientos, String iban) {
        try {
            ObjectMapper mapper = new ObjectMapper();

            File carpeta = new File("C:/TRABAJO/tareaJson");
            if (!carpeta.exists()) carpeta.mkdirs();

            String nombre = "movimientos_" + iban + "_" + LocalDate.now() + ".json";

            File fichero = new File(carpeta, nombre);

            mapper.writerWithDefaultPrettyPrinter().writeValue(fichero, movimientos);

            System.out.println("JSON guardado en: " + fichero.getAbsolutePath());

        } catch (Exception e) {
            System.err.println("Error guardando JSON: " + e.getMessage());
        }
    }
}

