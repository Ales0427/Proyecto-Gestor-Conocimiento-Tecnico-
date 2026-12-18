package com.REA.SGCO.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.REA.SGCO.dto.SolucionRequest;
import com.REA.SGCO.dto.SolucionResponse;
import com.REA.SGCO.entity.ErrorPaso;
import com.REA.SGCO.entity.Solucion;
import com.REA.SGCO.repository.ErrorPasoRepository;
import com.REA.SGCO.repository.SolucionRepository;

@Service
@Transactional
public class SolucionService {

    private final SolucionRepository repository;
    private final ErrorPasoRepository errorRepository;

    public SolucionService(SolucionRepository repository, ErrorPasoRepository errorRepository) {
        this.repository = repository;
        this.errorRepository = errorRepository;
    }

    public SolucionResponse crear(Long idError, SolucionRequest request) {
        ErrorPaso error = errorRepository.findByIdAndActivoTrue(idError)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Error no encontrado"));
        Solucion solucion = new Solucion();
        solucion.setError(error);
        return guardar(solucion, request);
    }

    public SolucionResponse actualizar(Long id, SolucionRequest request) {
        return guardar(buscar(id), request);
    }

    // Borrado lógico
    public void eliminar(Long id) {
        buscar(id).setActivo(false);
    }

    private SolucionResponse guardar(Solucion solucion, SolucionRequest request) {
        solucion.setDescripcion(request.descripcion().trim());
        return SolucionResponse.de(repository.saveAndFlush(solucion));
    }

    private Solucion buscar(Long id) {
        return repository.findByIdAndActivoTrue(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Solución no encontrada"));
    }
}
