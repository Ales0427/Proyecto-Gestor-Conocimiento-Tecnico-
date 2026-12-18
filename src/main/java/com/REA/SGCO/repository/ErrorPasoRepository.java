package com.REA.SGCO.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.REA.SGCO.entity.ErrorPaso;

public interface ErrorPasoRepository extends JpaRepository<ErrorPaso, Long> {

    Optional<ErrorPaso> findByIdAndActivoTrue(Long id);

    List<ErrorPaso> findByPasoIdAndActivoTrueOrderByNombre(Long idPaso);
}